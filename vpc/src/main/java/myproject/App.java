package myproject;

import java.util.Map;

import com.pulumi.Pulumi;
import com.pulumi.core.Output;
import com.pulumi.aws.s3.BucketArgs;
import com.pulumi.aws.s3.Bucket;

public class App {
    public static void main(String[] args) {
        Pulumi.run(ctx -> {
            var bucket = new Bucket("my-bucket", BucketArgs.builder()
                    .tags(Map.of("Name", "Demo", "Owner", "Christian")).build());
            ctx.export("bucketName", bucket.bucket());
        });
    }
}
