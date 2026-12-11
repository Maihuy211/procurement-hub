#!/bin/sh
set -e
mc alias set local http://minio:9000 "${MINIO_ROOT_USER}" "${MINIO_ROOT_PASSWORD}"
for bucket in ph-contracts ph-quotations ph-invoices ph-documents ph-ai-sources; do
  mc mb --ignore-existing "local/${bucket}"
done
echo "MinIO buckets initialized."
