Backend-Service repository
--------------------------
1.api-gateway : 8080
2.cart-services:8001
3.discovery-services:8761
4.inventory-services:8002
5.logistic-services:8003
6.notification-services:8010
7.order-services:8004
8.payment-services:8011
9.product-services: 8006
10.user-behaviour-services:8007
11.user-services:8000
12.Orchestrator-services:8091
13.ElasticSearch: 9200
14.Zookeeper:2181
15.Kafka:9092
16.AI-Python-Service:8008
17.User-Behavior:8009

Jobs Details
-----------------------------
1. runBillingJob (Completed)
2. Dynamic discount -  Storage Procedure (Completed)
3. Stock Table - Expiry Item  (Not completed) 
4. MappingItemSeasonal  Sessional Item need to be change Inactive 



################################### Installation ElasticSearch In Ubuntu #########################################
sudo apt update
sudo apt install openjdk-17-jdk -y
curl -fsSL https://artifacts.elastic.co/GPG-KEY-elasticsearch | sudo gpg --dearmor -o /usr/share/keyrings/elasticsearch-keyring.gpg
echo "deb [signed-by=/usr/share/keyrings/elasticsearch-keyring.gpg] https://artifacts.elastic.co/packages/8.x/apt stable main" | sudo tee /etc/apt/sources.list.d/elastic-8.x.list
sudo apt update
sudo apt install elasticsearch -y

sudo systemctl daemon-reload
sudo systemctl enable elasticsearch
sudo systemctl start elasticsearch
sudo systemctl status elasticsearch

Quick One-Line Status Check
systemctl is-active elasticsearch



Edit Configuration
sudo nano /etc/elasticsearch/elasticsearch.yml

SECURITY
Enable security features
xpack.security.enabled: true
xpack.security.enrollment.enabled: true

LOG
sudo tail -n 50 /var/log/elasticsearch/elasticsearch.log

From your app server, try:


curl -v http://192.168.6.161:9200

or if SSL is enabled:

curl -vk https://192.168.5.37:9200

############################################################################## KAFKA ###########################################################
Installation KafkaIn Ubuntu
wget https://downloads.apache.org/kafka/3.8.0/kafka_2.13-3.8.0.tgz
tar -xvzf kafka_2.13-3.8.0.tgz
sudo mv kafka_2.13-3.8.0 /opt/kafka
cd /opt/kafka

RUN KAFKA IN BACKGROUND - Zookeeper 768160 Server 769039
nohup /opt/kafka/bin/zookeeper-server-start.sh /opt/kafka/config/zookeeper.properties > /opt/kafka/zookeeper.log 2>&1 &
nohup /opt/kafka/bin/kafka-server-start.sh /opt/kafka/config/server.properties > /opt/kafka/kafka.log 2>&1 &

STOP KAFKA
./bin/kafka-server-stop.sh

CHECK RUN
ps aux | grep zookeeper
ps aux | grep kafka.Kafka


KAFKA Restart
pkill -f kafka.Kafka

Kafka's Data Directory
dataDir=/opt/kafka/logs/zookeeper
log.dirs=/opt/kafka/logs/server

Kafka log ## "KafkaServer started"
tail /opt/kafka/kafka.log
tail -n 50 /opt/kafka/kafka.log

Topic test
<<<<<<< HEAD
/opt/kafka/bin/kafka-topics.sh --list --bootstrap-server 192.168.5.37:9092
=======
/opt/kafka/bin/kafka-topics.sh --list --bootstrap-server 192.168.5.37:9092
>>>>>>> 5ed7cb14572853dee281d74cc7ac99ff92d9ec71

Topics
event.audit
inventory.reserved
inventory.updated
logistics.created
notification.send
order.cancelled
order.confirmed
order.created
order.status.updated
payment.initiated
payment.status.updated
refund.initiated
shipment.created 


FIX: Add these two lines to your config

Edit:

config/server.properties


Add these lines at the top (uncomment + modify):

listeners=PLAINTEXT://0.0.0.0:9092
advertised.listeners=PLAINTEXT://192.168.5.37:9092

Port Listion Test : ss -tulnp | grep 9092

Show upate Configuration : grep -i listeners config/server.properties

Test Kafka connection manually
Create Topics
bin/kafka-topics.sh --create --topic test-topic --partitions 1 --replication-factor 1 --bootstrap-server 192.168.5.37:9092

List All Topics
bin/kafka-topics.sh --list --bootstrap-server 192.168.5.37:9092

Producer Test
bin/kafka-console-producer.sh --broker-list 192.168.5.37:9092 --topic test-topic

Consumer Test
bin/kafka-console-consumer.sh --bootstrap-server 192.168.5.37:9092 --topic test-topic --from-beginning

All Consumer Details
<<<<<<< HEAD
kaniskar@SE-CPU-015:/opt/kafka/bin$ ./kafka-consumer-groups.sh --bootstrap-server 192.168.5.37:9092 --list
=======
kaniskar@SE-CPU-015:/opt/kafka/bin$ ./kafka-consumer-groups.sh --bootstrap-server 192.168.5.37:9092 --list


###################################################### DOCKER INSTALLATION ###########################################################




Reward Points Scenario : 
---------------------------------------------
1. First Time Order
2. Every Order based on the amount


Pending Item
---------------------------------------------
1. Payment Progress    -- In progress
2. Reward Points       -- Incompleted
3. Deals of the week   -- Incompleted

Later
---------------------------------------------
5.  Night Jobs
6.  Notification 
7.  Sessional Item Manage from admin
8.  Deals of the week manage from admin
9.  Pagenation in admin portal
10. Pagenation in mobile portal
>>>>>>> 5ed7cb14572853dee281d74cc7ac99ff92d9ec71



Deals of the week
------------------
is_deal_applied  (BOOLEAN)
deal_percentage  (DECIMAL)
deal_id          (FK to DealsOfWeek)
