create table if not exists "user" (
    id serial primary key,
    name VARCHAR(100) not null,
    email VARCHAR(255) not null,
    password VARCHAR(255) not null,
    phone_number BIGINT not null
);

create index if not exists idx_user on "user"(id, name);

create table if not exists venue (
    id serial primary key,
    name VARCHAR(100) not null,
    address_line_1 VARCHAR(500) not null,
    address_line_2 VARCHAR(500) not null,
    city VARCHAR(250) not null,
    state VARCHAR(250) not null,
    zip_code VARCHAR(20) not null,
    country VARCHAR(250) not null,
    total_seating_capacity INT,
    venue_type VARCHAR(50)
);

create index if not exists idx_venue on venue(id, name);

create table if not exists events (
    id serial primary key,
    name VARCHAR(100) not null,
    description VARCHAR(255),
    event_start_date TIMESTAMP,
    event_end_date TIMESTAMP,
    event_type VARCHAR(50),
    venue_id BIGINT NOT NULL REFERENCES venue(id) ON UPDATE CASCADE ON DELETE CASCADE
);

create index if not exists idx_events on events(event_start_date, event_end_date);

create table if not exists ticket (
    id serial primary key,
    user_id BIGINT NOT NULL REFERENCES "user"(id) ON UPDATE CASCADE ON DELETE CASCADE,
    ticket_type VARCHAR(50),
    price DECIMAL,
    quantity INTEGER,
    event_id BIGINT NOT NULL REFERENCES events(id) ON UPDATE CASCADE ON DELETE CASCADE
);

create index if not exists idx_ticket on ticket(id, user_id);

