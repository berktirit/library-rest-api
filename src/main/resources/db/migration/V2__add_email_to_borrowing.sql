ALTER TABLE book_borrowing ADD COLUMN borrower_email VARCHAR(255);
UPDATE book_borrowing SET borrower_email = 'unknown@example.com' WHERE borrower_email IS NULL;
ALTER TABLE book_borrowing ALTER COLUMN borrower_email SET NOT NULL;
