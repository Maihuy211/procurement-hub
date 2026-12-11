-- =============================================================================
-- Procurement Hub PostgreSQL 16 Initialization (Database per Service + Least-Privilege Roles)
-- Matches SRS v2.0 Table 165 (SVC-01..SVC-11 -> 11 Logical DBs, 0 cross-service FK)
-- =============================================================================

CREATE ROLE ph_svc_01_app WITH LOGIN PASSWORD 'change_me_svc01';
CREATE ROLE ph_svc_02_app WITH LOGIN PASSWORD 'change_me_svc02';
CREATE ROLE ph_svc_03_app WITH LOGIN PASSWORD 'change_me_svc03';
CREATE ROLE ph_svc_04_app WITH LOGIN PASSWORD 'change_me_svc04';
CREATE ROLE ph_svc_05_app WITH LOGIN PASSWORD 'change_me_svc05';
CREATE ROLE ph_svc_06_app WITH LOGIN PASSWORD 'change_me_svc06';
CREATE ROLE ph_svc_07_app WITH LOGIN PASSWORD 'change_me_svc07';
CREATE ROLE ph_svc_08_app WITH LOGIN PASSWORD 'change_me_svc08';
CREATE ROLE ph_svc_09_app WITH LOGIN PASSWORD 'change_me_svc09';
CREATE ROLE ph_svc_10_app WITH LOGIN PASSWORD 'change_me_svc10';
CREATE ROLE ph_svc_11_app WITH LOGIN PASSWORD 'change_me_svc11';

CREATE DATABASE db_identity_org OWNER ph_svc_01_app;
CREATE DATABASE db_supplier     OWNER ph_svc_02_app;
CREATE DATABASE db_procurement  OWNER ph_svc_03_app;
CREATE DATABASE db_approval     OWNER ph_svc_04_app;
CREATE DATABASE db_order        OWNER ph_svc_05_app;
CREATE DATABASE db_warehouse    OWNER ph_svc_06_app;
CREATE DATABASE db_finance      OWNER ph_svc_07_app;
CREATE DATABASE db_document     OWNER ph_svc_08_app;
CREATE DATABASE db_notification OWNER ph_svc_09_app;
CREATE DATABASE db_analytics    OWNER ph_svc_10_app;
CREATE DATABASE db_ai_vector    OWNER ph_svc_11_app;

\connect db_ai_vector
CREATE EXTENSION IF NOT EXISTS vector;
