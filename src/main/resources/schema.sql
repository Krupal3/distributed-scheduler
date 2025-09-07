-- ShedLock table
CREATE TABLE IF NOT EXISTS shedlock (
    name VARCHAR(64) NOT NULL,
    lock_until TIMESTAMP NOT NULL,
    locked_at TIMESTAMP NOT NULL,
    locked_by VARCHAR(255) NOT NULL,
    PRIMARY KEY (name)
);

-- Audit log table
CREATE TABLE IF NOT EXISTS batch_job_audit (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    job_name VARCHAR(100) NOT NULL,
    executed_at TIMESTAMP NOT NULL,
    instance_id VARCHAR(100) NOT NULL
);