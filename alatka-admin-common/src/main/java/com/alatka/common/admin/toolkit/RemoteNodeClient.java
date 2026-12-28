package com.alatka.common.admin.toolkit;

import com.alatka.common.admin.model.ResMessage;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.core.task.SyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class RemoteNodeClient implements InitializingBean {

    private RestTemplate restTemplate;

    private TaskExecutor taskExecutor;

    public RemoteNodeClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, String> execute(List<String> uris, String path, Object request) {
        Map<String, String> resultMap = new ConcurrentHashMap<>(uris.size());

        CompletableFuture<Void> completableFuture = uris.stream()
                .map(uri -> uri.startsWith("http://") || uri.startsWith("https://") ? uri : "http://" + uri)
                .map(uri -> uri.endsWith("/") ? uri : uri.concat("/"))
                .map(uri -> uri.concat(path.startsWith("/") ? path.substring(1) : path))
                .map(url -> this.doExecute(url, request, resultMap))
                .collect(Collectors.collectingAndThen(Collectors.toList(),
                        list -> CompletableFuture.allOf(list.toArray(new CompletableFuture[0]))));
        completableFuture.join();
        return resultMap;
    }

    private CompletableFuture<Void> doExecute(String url, Object request, Map<String, String> resultMap) {
        return CompletableFuture.supplyAsync(() -> restTemplate.postForObject(url, request, ResMessage.class), taskExecutor)
                .handleAsync((resMessage, ex) -> {
                    if (ex != null) {
                        return ex.getCause() != null ? ex.getCause().getMessage() : ex.getMessage();
                    }
                    if (resMessage == null || !resMessage.isSuccess()) {
                        return resMessage == null ? "null response" : resMessage.getMsg();
                    }
                    return "success";
                })
                .thenApply(msg -> msg == null ? "unknown error" : msg.length() > 80 ? msg.substring(0, 80) : msg)
                .thenAccept(result -> resultMap.put(url, result));
    }

    public void setTaskExecutor(TaskExecutor taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

    public void afterPropertiesSet() {
        if (restTemplate == null) {
            throw new IllegalArgumentException("restTemplate is null");
        }
        if (taskExecutor == null) {
            taskExecutor = new SyncTaskExecutor();
        }
    }
}
