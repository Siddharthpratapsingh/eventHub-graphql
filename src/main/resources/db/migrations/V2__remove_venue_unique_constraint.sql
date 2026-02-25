-- Remove unique constraint on venue_id in events table to allow multiple events per venue
ALTER TABLE events DROP CONSTRAINT IF EXISTS ukqka83gbjmaflc1ko37xkpojof;

-- Also drop any other potential unique constraint names Hibernate might have generated
DO $$
DECLARE
    constraint_name TEXT;
BEGIN
    FOR constraint_name IN
        SELECT conname FROM pg_constraint 
        WHERE conrelid = 'events'::regclass 
        AND contype = 'u' 
        AND conname LIKE '%venue%'
    LOOP
        EXECUTE 'ALTER TABLE events DROP CONSTRAINT IF EXISTS ' || constraint_name;
    END LOOP;
END $$;
