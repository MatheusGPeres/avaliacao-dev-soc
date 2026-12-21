CREATE TABLE funcionario (rowid bigint auto_increment PRIMARY KEY, nm_funcionario VARCHAR(255) NOT NULL);
INSERT INTO funcionario (nm_funcionario) VALUES ('João'), ('Maria'), ('José'), ('Joana');

CREATE TABLE agenda (
	rowid bigint auto_increment PRIMARY KEY,
	nm_agenda VARCHAR(255) NOT NULL,
	periodo_disponivel INT NOT NULL CHECK (periodo_disponivel IN (1, 2, 3))
);
INSERT INTO agenda (nm_agenda, periodo_disponivel) VALUES ('Dr. Carlos - Clínico Geral', 1), ('Audiometria', 2), ('Laboratório', 3);

CREATE TABLE compromisso (
	rowid bigint auto_increment PRIMARY KEY,
	cd_funcionario bigint NOT NULL,
	cd_agenda bigint NOT NULL,
	dt_compromisso DATE NOT NULL,
	hr_compromisso TIME NOT NULL,
	FOREIGN KEY (cd_funcionario) REFERENCES funcionario(rowid),
	FOREIGN KEY (cd_agenda) REFERENCES agenda(rowid)
);
INSERT INTO compromisso (cd_funcionario, cd_agenda, dt_compromisso, hr_compromisso) VALUES (2, 1, '2026-12-22', '09:00'), (1, 2, '2026-12-23', '14:00'), (3, 3, '2026-12-28', '10:30');