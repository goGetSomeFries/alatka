package com.alatka.support.parsed.util;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static List<Path> getClasspathFile(String classpath, String suffix) {
        List<Path> list = new ArrayList<>();
        try {
            DirectoryStream<Path> paths =
                    Files.newDirectoryStream(Paths.get(FileUtil.class.getResource(classpath).getPath()), suffix);
            paths.forEach(list::add);
            return list;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException {
/*
        List<Path> list = getClasspathFile("/", "*.8583");
        list.forEach(System.out::println);
*/
        System.out.println(FileUtil.class.getResource("/META"));
    }
}
