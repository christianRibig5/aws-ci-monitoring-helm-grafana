## Getting Started

## scripts/
   ├── create-cluster.sh
   ├── destroy-cluster.sh

## Requirements for using the scripts :
- macOS/Linux OR
- Windows with Git Bash OR WSL


## If you want run this project without the script.

1. Deploy the VPC first:
   cd vpc
   pulumi up

2. Get the VPC stack reference:
   pulumi stack ls

3. Copy the stack reference from the URL/name.
   Format:
   organization/project/stack

   Example:
   christianRibig5/vpc/dev

4. Open:

   eks-cluster/src/main/java/myproject/Variables.java

5. Replace:
   REPLACE_WITH_VPC_STACK_REFERENCE

   with your real VPC stack reference.

6. Deploy EKS:
   cd ../eks-cluster
   pulumi up