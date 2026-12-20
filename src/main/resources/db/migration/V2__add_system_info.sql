ALTER TABLE recordings
    ADD COLUMN created_by VARCHAR(100),
    ADD COLUMN updated_at TIMESTAMPTZ,
    ADD COLUMN updated_by VARCHAR(100);

UPDATE recordings
SET updated_at = created_at
WHERE updated_at IS NULL;

ALTER TABLE recordings
    ALTER COLUMN updated_at SET NOT NULL;