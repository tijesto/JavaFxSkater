DROP TABLE IF EXISTS run_trik;
DROP TABLE IF EXISTS run;
DROP TABLE IF EXISTS skejter_natjecanje;
DROP TABLE IF EXISTS skejter_brand;
DROP TABLE IF EXISTS skejter_park;
DROP TABLE IF EXISTS skejter_trik;
DROP TABLE IF EXISTS natjecanje;
DROP TABLE IF EXISTS brand_opreme;
DROP TABLE IF EXISTS skate_park;
DROP TABLE IF EXISTS trik;
DROP TABLE IF EXISTS skejter;
DROP TABLE IF EXISTS korisnik;


CREATE TABLE skejter (
id              INT AUTO_INCREMENT PRIMARY KEY,
ime             VARCHAR(100) NOT NULL,
nadimak         VARCHAR(100),
stance          VARCHAR(10)  NOT NULL CHECK (stance IN ('regular', 'goofy')),
datum_rodenja  DATE,
nacionalnost    VARCHAR(100),
fotografija     VARCHAR(500)
);


CREATE TABLE trik (
id          INT AUTO_INCREMENT PRIMARY KEY,
naziv       VARCHAR(100) NOT NULL
);


CREATE TABLE skate_park (
id      INT AUTO_INCREMENT PRIMARY KEY,
naziv   VARCHAR(150) NOT NULL,
grad VARCHAR(100)
);


CREATE TABLE brand_opreme (
id                 INT AUTO_INCREMENT PRIMARY KEY,
naziv              VARCHAR(100) NOT NULL,
tip_opreme         VARCHAR(20)  NOT NULL CHECK (tip_opreme IN ('daska', 'trucks', 'kotaci', 'obuca'))
);


CREATE TABLE natjecanje (
id        INT AUTO_INCREMENT PRIMARY KEY,
naziv     VARCHAR(150) NOT NULL,
datum     DATE,
lokacija  VARCHAR(150)
);


CREATE TABLE skejter_trik (
skejter_id  INT NOT NULL,
trik_id     INT NOT NULL,
PRIMARY KEY (skejter_id, trik_id),
FOREIGN KEY (skejter_id) REFERENCES skejter(id) ON DELETE CASCADE,
FOREIGN KEY (trik_id)    REFERENCES trik(id)    ON DELETE CASCADE
);
CREATE INDEX idx_skejter_trik_trik ON skejter_trik(trik_id);


CREATE TABLE skejter_park (
skejter_id  INT NOT NULL,
park_id     INT NOT NULL,
PRIMARY KEY (skejter_id, park_id),
FOREIGN KEY (skejter_id) REFERENCES skejter(id)    ON DELETE CASCADE,
FOREIGN KEY (park_id)    REFERENCES skate_park(id) ON DELETE CASCADE
);
CREATE INDEX idx_skejter_park_park ON skejter_park(park_id);


CREATE TABLE skejter_brand (
skejter_id  INT NOT NULL,
brand_id    INT NOT NULL,
PRIMARY KEY (skejter_id, brand_id),
FOREIGN KEY (skejter_id) REFERENCES skejter(id)      ON DELETE CASCADE,
FOREIGN KEY (brand_id)   REFERENCES brand_opreme(id) ON DELETE CASCADE
);


CREATE TABLE skejter_natjecanje (
skejter_id     INT NOT NULL,
natjecanje_id  INT NOT NULL,
rezultat       VARCHAR(100),
PRIMARY KEY (skejter_id, natjecanje_id),
FOREIGN KEY (skejter_id)    REFERENCES skejter(id)    ON DELETE CASCADE,
FOREIGN KEY (natjecanje_id) REFERENCES natjecanje(id) ON DELETE CASCADE
);


CREATE TABLE run (
id               INT AUTO_INCREMENT PRIMARY KEY,
skejter_id       INT NOT NULL,
naziv            VARCHAR(100) NOT NULL,
datum_kreiranja  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
trikovi          VARCHAR(1000),
FOREIGN KEY (skejter_id) REFERENCES skejter(id) ON DELETE CASCADE
);


CREATE TABLE korisnik(
id INT AUTO_INCREMENT PRIMARY KEY,
korisnickoIme VARCHAR(50) unique,
lozinka VARCHAR(50),
administrator BOOLEAN
);