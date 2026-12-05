package test.data;

import java.io.File;
import java.util.stream.Stream;

public class UploadImageGenerator {

    public static Stream<test.module.response.ResponseUploadImage> generateImage() {
        return Stream.of(new test.module.response.ResponseUploadImage(1, "dog", new File("src/test/resources/15.jpg")), new test.module.response.ResponseUploadImage(2, "kot", new File("src/test/resources/German_Shepherd_(51729974027).jpg")));
    }
}