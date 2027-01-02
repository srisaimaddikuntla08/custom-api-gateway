CREATE DATABASE IF NOT EXISTS `api-management-service`;
CREATE DATABASE IF NOT EXISTS `api-gateway-service`;
CREATE DATABASE IF NOT EXISTS `api-history-service`;

GRANT ALL PRIVILEGES ON `api-management-service`.* TO 'user'@'%';
GRANT ALL PRIVILEGES ON `api-gateway-service`.* TO 'user'@'%';
GRANT ALL PRIVILEGES ON `api-history-service`.* TO 'user'@'%';

FLUSH PRIVILEGES;
