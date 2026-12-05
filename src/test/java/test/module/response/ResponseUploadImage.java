package test.module.response;

import java.io.File;

public class ResponseUploadImage {

    private long id;
    private String additionalMetadata;
    private File file;

    public ResponseUploadImage() {
    }

    public ResponseUploadImage(long id, String additionalMetadata, File file) {
        this.id = id;
        this.additionalMetadata = additionalMetadata;
        this.file = file;
    }

    public long getId() {
        return id;
    }

    public String getAdditionalMetadata() {
        return additionalMetadata;
    }

    public File getFile() {
        return file;
    }
}