#!/bin/bash
set -euo pipefail

echo "===================================="
echo "STEP 1: Create VPC using Pulumi"
echo "===================================="

cd vpc

pulumi up --yes

ORG=$(pulumi whoami)
PROJECT=$(grep '^name:' Pulumi.yaml | awk '{print $2}')
STACK=$(pulumi stack --show-name)

VPC_STACK_REFERENCE="${ORG}/${PROJECT}/${STACK}"

echo "VPC Stack Reference: ${VPC_STACK_REFERENCE}"

cd ../eks-cluster

echo "===================================="
echo "STEP 2: Set VPC Stack Reference"
echo "===================================="

pulumi config set vpcStackReference "${VPC_STACK_REFERENCE}"

echo "===================================="
echo "STEP 3: Create EKS Cluster using Pulumi"
echo "===================================="

pulumi up --yes

echo "✅ VPC and EKS cluster created successfully!"