package com.alatka;

import com.alatka.connection.config.model.ConnectionModel;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.IOException;

public class YamlUtil {

    private static ObjectMapper OBJECT_MAPPER = new ObjectMapper(new YAMLFactory());

    static {
        OBJECT_MAPPER.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public static <T> T getObject(File file, String rootName, Class<T> clazz) {
        try {
            return OBJECT_MAPPER.readerFor(clazz).withRootName(rootName).readValue(file);
        } catch (IOException e) {
            throw new RuntimeException("获取yaml文件错误", e);
        }
    }

    public static void main(String[] args) throws IOException {
        ClassPathResource resource = new ClassPathResource("gateway.yml");
        ConnectionModel model = getObject(resource.getFile(), "alatka.connection", ConnectionModel.class);
        System.out.println(model);
    }
}
