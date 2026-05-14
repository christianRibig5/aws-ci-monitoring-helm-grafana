package myproject;

import java.util.List;
import java.util.Map;

import com.pulumi.Pulumi;
import com.pulumi.core.Output;
import com.pulumi.aws.s3.Bucket;

public class App {
    public static void main(String[] args) {
        List<String> buckets = List.of(
                "my-bucket1",
                "my-bucket2",
                "my-bucket3");
        Pulumi.run(ctx -> {
            buckets.forEach(name -> {
                var bucket = new Bucket(name, BucketArgs.builder()
                        .tags(Map.of(
                                "Name", "Pulumi S3 bucket Demo",
                                "Environment", "Dev",
                                "Owner", "Christian Onyeuwku"))
                        .build());
                ctx.export(name, bucket.bucket());
            });
            // var bucket = new Bucket("my-bucket", BucketArgs.builder()
            // .tags(Map.of("Name", "Demo", "Owner", "Christian")).build());
            // ctx.export("bucketName", bucket.bucket());
        });
    }
}
