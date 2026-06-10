CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TYPE file_status AS ENUM('ACTIVE', 'PENDING', 'UPLOADED');

/*
* CREATE TABLE users(
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
	username VARCHAR(30) NOT NULL,
	email VARCHAR(40) NOT NULL,
	password TEXT NOT NULL,
	created_at TIMESTAMP DEFAULT NOW(),
	updated_at TIMESTAMP DEFAULT NOW()
* );
*/

CREATE TABLE folders(
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
	name VARCHAR(60),
	owner_id UUID NOT NULL,
	parent_id UUID,

	CONSTRAINT fk_folders_parent FOREIGN KEY (parent_id) REFERENCES folders (id) ON DELETE CASCADE
--	CONSTRAINT fk_folders_owner FOREIGN KEY (owner_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE files(
	id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
	owner_id UUID NOT NULL,
	folder_id UUID NOT NULL,
	filename VARCHAR(60),
	mime_type VARCHAR(60),
	size INTEGER NOT NULL,
	created_at TIMESTAMP DEFAULT NOW(),
	status file_status NOT NULL DEFAULT 'PENDING',

--	CONSTRAINT fk_files_owner FOREIGN KEY (owner_id) REFERENCES users (id) ON DELETE CASCADE,
	CONSTRAINT fk_files_folder FOREIGN KEY (folder_id) REFERENCES folders (id) ON DELETE CASCADE
);
