CREATE TABLE preferences (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid (),
    language VARCHAR(32) NOT NULL DEFAULT "pt-br",
    theme VARCHAR(18) NOT NULL DEFAULT "light",
    user_id UUID NOT NULL,
    CONSTRAINT fk_user_id FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);
