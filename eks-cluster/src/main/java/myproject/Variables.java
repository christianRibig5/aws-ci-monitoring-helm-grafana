package myproject;

import java.util.List;
import java.util.Map;

public class Variables {
    public static final String AWS_REGION = "ca-central-1";
    public static final String AWS_PROFILE = "devops";

    public static final String ENVIRONMENT_NAME = "dev";
    public static final String BUSINESS_DIVISION = "retail";

    public static final String CLUSTER_NAME = "eksdemo";
    public static final String CLUSTER_VERSION = null;

    public static final String CLUSTER_SERVICE_IPV4_CIDR = null;

    public static final boolean CLUSTER_ENDPOINT_PRIVATE_ACCESS = false;
    public static final boolean CLUSTER_ENDPOINT_PUBLIC_ACCESS = true;

    public static final List<String> CLUSTER_ENDPOINT_PUBLIC_ACCESS_CIDRS = List.of("0.0.0.0/0");

    public static final Map<String, String> COMMON_TAGS = Map.of(
            "ManagedBy", "Pulumi",
            "Owner", "Christian Onyeukwu",
            "Environment", ENVIRONMENT_NAME,
            "BusinessDivision", BUSINESS_DIVISION,
            "Project", "EKS");

    public static final List<String> NODE_INSTANCE_TYPES = List.of("t3.medium");

    public static final String NODE_CAPACITY_TYPE = "ON_DEMAND";

    public static final int NODE_DISK_SIZE = 20;

}
