CREATE TABLE tasks
(
    id          SERIAL PRIMARY KEY NOT NULL,
    title       VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    status      VARCHAR(255)  NOT NULL,
    created_at  TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW()
);

CREATE TABLE users
(
    id_user  SERIAL PRIMARY KEY NOT NULL,
    gmail    VARCHAR(255),
    password VARCHAR(255)
);

ALTER TABLE users
    ADD CONSTRAINT uc_users_gmail UNIQUE (gmail);

CREATE INDEX idx_task_created_at ON tasks (created_at);

CREATE INDEX  idx_task_status ON tasks (status);