DROP DATABASE IF EXISTS currency;
CREATE DATABASE currency;
USE currency;

    create table CURRENCY(
        id INT NOT NULL AUTO_INCREMENT,
        abbreviation varchar(10) not null,
        name varchar(50) not null,
        rate decimal (12,4) not null,
        primary key (id)
    );
    insert into CURRENCY (abbreviation, name, rate) values
                ('EUR', 'Euro', 1.0),
                ('USD', 'US Dollar', 1.10),
                ('GBP', 'British Pound', 0.84),
                ('JPY', 'Japanese Yen', 174.0),
                ('SEK', 'Swedish Krona', 11.21),
                ('VND', 'Vietnamese Dong', 28279.0),
                ('NOK', 'Norwegian Krone', 10.64),
                ('CHF', 'Swiss Franc', 0.92),
                ('CAD', 'Canadian Dollar', 1.54);

DROP USER IF EXISTS 'appuser'@'localhost';
CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'password';
GRANT SELECT ON currency.* TO 'appuser'@'localhost';