#!/bin/sh
set -e
TOPICS="
ph.identity.events:3
ph.supplier.events:3
ph.sourcing.events:6
ph.approval.events:6
ph.order.events:6
ph.warehouse.events:6
ph.finance.events:6
ph.document.events:3
ph.ai.events:3
ph.audit.events:6
ph.sourcing.events.dlt:3
"
for entry in $TOPICS; do
  topic=$(echo "$entry" | cut -d: -f1)
  parts=$(echo "$entry" | cut -d: -f2)
  /opt/kafka/bin/kafka-topics.sh --bootstrap-server kafka:9092 --create --if-not-exists --topic "$topic" --partitions "$parts" --replication-factor 1
done
echo "Kafka topics initialized."
