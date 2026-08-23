ALTER TABLE payments
    ADD CONSTRAINT uk_payments_booking_id UNIQUE (booking_id);