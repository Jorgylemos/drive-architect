CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE users(
	id UUID DEFAULT PRIMARY KEY gen_random_uuid(),
	full_name VARCHAR(60) NOT NULL,
	display_name VARCHAR(25) NOT NULL,
	avatar_url TEXT,
	biography VARCHAR(250),
	status VARCHAR(25) NOT NULL,
	created_at TIMESTAMPTZ DEFAULT NOW(),
	updated_at TIMESTAMPTZ DEFAULT NOW()
)
