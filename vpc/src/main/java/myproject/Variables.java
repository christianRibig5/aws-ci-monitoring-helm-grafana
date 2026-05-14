package myproject;

import java.util.Map;

public class Variables {
    public static final String ENVIRONMENT_NAME = "dev";
    public static final String VPC_CIDR = "10.0.0.0/16";
    public static final Integer SUBNET_NEWBIT = 8;
    public static final Integer SUBNET_COUNT = 3;
    public static final Map<String, String> COMMON_TAGS = Map.of(
            "Environment", "Dev",
            "Owner", "Christian Onyeukwu",
            "Project", "Networking",
            "ManagedBy", "Pulumi",
            "IaCTool", "Pulumi");

}
