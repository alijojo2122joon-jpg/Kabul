CREATE TABLE reports (id TEXT PRIMARY KEY, owner_id TEXT NOT NULL, category TEXT NOT NULL, address TEXT NOT NULL, description TEXT NOT NULL, latitude REAL, longitude REAL, photo_key TEXT NOT NULL, photo_type TEXT NOT NULL, status TEXT NOT NULL DEFAULT 'received', created_at TEXT NOT NULL, updated_at TEXT NOT NULL, note TEXT NOT NULL DEFAULT '');
--> statement-breakpoint
CREATE INDEX reports_owner ON reports(owner_id,created_at);
--> statement-breakpoint
CREATE INDEX reports_date ON reports(created_at);
