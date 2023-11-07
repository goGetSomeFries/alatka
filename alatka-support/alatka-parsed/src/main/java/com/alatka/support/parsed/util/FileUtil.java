package com.alatka.support.parsed.util;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static List<Path> getClasspathFiles(String classpath, String suffix) {
        List<Path> list = new ArrayList<>();
        try {
            DirectoryStream<Path> paths =
                    Files.newDirectoryStream(Paths.get(FileUtil.class.getResource(classpath).toURI()), suffix);
            paths.forEach(list::add);
            return list;
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

}
