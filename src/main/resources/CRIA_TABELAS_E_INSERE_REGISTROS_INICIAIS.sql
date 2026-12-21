CREATE TABLE funcionario (rowid bigint auto_increment, nm_funcionario VARCHAR(255));
INSERT INTO funcionario (nm_funcionario) VALUES ('João'), ('Maria'), ('José'), ('Joana');

CREATE TABLE agenda (
	rowid bigint auto_increment PRIMARY KEY, 
	nm_agenda VARCHAR(255) NOT NULL, 
	periodo_disponivel INT NOT NULL CHECK (periodo_disponivel IN (1, 2, 3)));
INSERT INTO agenda (nm_agenda, periodo_disponivel) VALUES ('Dr. Carlos - Clínico Geral', 1), ('Audiometria', 2), ('Laboratório', 3);