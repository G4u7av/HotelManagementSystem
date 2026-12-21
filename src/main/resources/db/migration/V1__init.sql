BEGIN; 
    Set LOCAL lock_timeout = '2s';
    SET LOCAL statement_timeout = '5min';
    SET LOCAL idle_in_transaction_session_timeout = '30s';
    CREATE SCHEMA IF NOT EXISTS auth;
    CREATE TABLE IF NOT EXISTS auth.users (
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        email TEXT UNIQUE NOT NULL,
        first_name TEXT not null,
        last_name TEXT not null,
        email_verified boolean not null default false,
        phone TEXT not null,
        updated_at TIMESTAMPTZ Default NOW(),
        created_at TIMESTAMPTZ DEFAULT NOW()
    );


    CREATE TYPE provider_status AS ENUM ('email', 'google');
    create table IF NOT EXISTS auth.accounts(
        id UUID primary key DEFAULT gen_random_uuid(),
        user_id UUID not null REFERENCES auth.users(id) ON DELETE CASCADE,
        provider provider_status not null,
        provider_user_id TEXT,
        hash_password TEXT,
        created_at TIMESTAMPTZ DEFAULT NOW(),
        updated_at TIMESTAMPTZ DEFAULT NOW()
    );

    create table IF NOT EXISTS auth.sessions (
        id UUID primary key DEFAULT gen_random_uuid(),
        user_id UUID not null REFERENCES auth.users(id) ON DELETE CASCADE,
        refresh_token TEXT not null,
        expires_at TIMESTAMPTZ not null,
        created_at TIMESTAMPTZ DEFAULT NOW(),
        updated_at TIMESTAMPTZ DEFAULT NOW()
    );

    CREATE TYPE otp_purpose AS ENUM ('signup' , 'reset_password' , 'login' , 'verify_email');
    create table IF NOT EXISTS auth.userOtps (
        id UUID primary key DEFAULT gen_random_uuid(),
        user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
        otp TEXT not null,
        purpose otp_purpose not null,
        consumed_at TIMESTAMPTZ,
        expires_at TIMESTAMPTZ not null,
        created_at TIMESTAMPTZ DEFAULT NOW(),
        updated_at TIMESTAMPTZ DEFAULT NOW()
    );
    ALTER TABLE auth.userOtps add constraint Unique_otp UNIQUE (user_id, purpose);

    CREATE TYPE roles AS ENUM ('CUSTOMER', 'HOTEL_OWNER', 'HOTEL_STAFF', 'ADMIN');
    CREATE table IF NOT EXISTS auth.role(
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        user_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE,
        role roles not null
    );

    CREATE SCHEMA IF NOT EXISTS hotel;
    CREATE TABLE IF NOT EXISTS hotel.hotels (
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        name TEXT not null,
        description TEXT,
        address TEXT,
        city TEXT,
        owner_id UUID NOT NULL REFERENCES auth.users(id) ON DELETE CASCADE
    );

    CREATE TABLE IF NOT EXISTS hotel.room_type(
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        name TEXT not null,
        description TEXT,
        capacity BIGINT,
        base_price DECIMAL(10, 2) not null,
        hotel_id UUID not null REFERENCES hotel.hotels(id)
    );

    CREATE TABLE IF NOT EXISTS hotel.room(
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        name TEXT not null,
        room_number BIGINT,
        room_type_id UUID not null REFERENCES hotel.room_type(id),
        status TEXT
    );

    CREATE SCHEMA IF NOT EXISTS booking;
    CREATE TABLE booking.bookings (
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        user_id UUID NOT NULL REFERENCES auth.users(id),
        room_id UUID NOT NULL REFERENCES hotel.room(id),
        check_in DATE NOT NULL,
        check_out DATE NOT NULL,
        status TEXT DEFAULT 'PENDING',
        total_amount DECIMAL(10, 2) NOT NULL,

        CONSTRAINT chk_booking_dates
        CHECK (check_out > check_in),

        CONSTRAINT chk_booking_amount
        CHECK (total_amount >= 0)
    );


    CREATE TABLE booking.payments (
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        booking_id UUID NOT NULL REFERENCES booking.bookings(id),
        amount DECIMAL(10, 2) NOT NULL,
        method TEXT NOT NULL,
        status TEXT DEFAULT 'PENDING',
        transaction_id TEXT UNIQUE,

        CONSTRAINT chk_payment_amount
        CHECK (amount >= 0)
    );


    CREATE TABLE reviews (
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        user_id UUID NOT NULL REFERENCES auth.users(id),
        hotel_id UUID NOT NULL REFERENCES hotel.hotels(id),
        rating int NOT NULL,
        comment TEXT,
        CONSTRAINT chk_review_rating
        CHECK (rating BETWEEN 1 AND 5)
    );


COMMIT;
