# Aluna: Júlia Cardozo Cavalcante
# Atividade 2

# Questão 2
CREATE DATABASE empresa;
USE empresa;

CREATE TABLE departamento (
    id_departamento INT AUTO_INCREMENT PRIMARY KEY,
    nome_departamento VARCHAR(100) NOT NULL
);

CREATE TABLE funcionario (
    id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
    nome_funcionario VARCHAR(100) NOT NULL,
    dependentes INT DEFAULT 0,
    salario DECIMAL(10,2) NOT NULL,
    cargo VARCHAR(50),
    id_departamento INT,
    FOREIGN KEY (id_departamento) REFERENCES departamento(id_departamento)
);


# Questão 3
INSERT INTO departamento (nome_departamento) VALUES
('Diretoria Geral'),
('Diretoria Financeira'),
('Departamento Pessoal'),
('Fábrica de Software');

INSERT INTO funcionario (nome_funcionario, dependentes, salario, cargo, id_departamento) VALUES
('Rodrigo Faro', 2, 5000.00, 'Analista', 1),
('Silvio Santos', 0, 3000.00, 'Assistente', 1),
('Hebe Camargo', 1, 8000.00, 'Gerente', 2),
('Roberto Carlos', 3, 2500.00, 'Auxiliar', 3),
('Fernanda Torres', 0, 4000.00, 'Desenvolvedor', 4),
('Selton Mello', 0, 10000.00, 'Gerente', 4);


# Questão 4
# a) Departamento com mais funcionários
CREATE VIEW vw_departamento_mais_funcionarios AS
SELECT d.nome_departamento, COUNT(f.id_funcionario) AS total_funcionarios
FROM departamento d
JOIN funcionario f ON d.id_departamento = f.id_departamento
GROUP BY d.id_departamento
HAVING COUNT(f.id_funcionario) = (
    SELECT MAX(contador)
    FROM (
        SELECT COUNT(f2.id_funcionario) AS contador
        FROM departamento d2
        JOIN funcionario f2 ON d2.id_departamento = f2.id_departamento
        GROUP BY d2.id_departamento
    ) AS sub
);

# b) Departamento com menos funcionários SEM dependentes
CREATE VIEW vw_departamento_menos_funcionarios_sem_dependentes AS
SELECT d.nome_departamento, COUNT(f.id_funcionario) AS total_funcionarios
FROM departamento d
JOIN funcionario f ON d.id_departamento = f.id_departamento
WHERE f.dependentes = 0
GROUP BY d.id_departamento
HAVING COUNT(f.id_funcionario) = (
    SELECT MIN(contador)
    FROM (
        SELECT COUNT(f2.id_funcionario) AS contador
        FROM departamento d2
        JOIN funcionario f2 ON d2.id_departamento = f2.id_departamento
        WHERE f2.dependentes = 0
        GROUP BY d2.id_departamento
    ) AS sub
);

# c) Departamentos que começam com “DIR” e seus funcionários
CREATE VIEW vw_departamentos_dir_funcionarios AS
SELECT d.nome_departamento, f.nome_funcionario
FROM departamento d
JOIN funcionario f ON d.id_departamento = f.id_departamento
WHERE d.nome_departamento LIKE 'DIR%';

# d) Funcionário com maior salário e o departamento
CREATE VIEW vw_funcionario_maior_salario AS
SELECT f.nome_funcionario, d.nome_departamento
FROM funcionario f
JOIN departamento d ON f.id_departamento = d.id_departamento
WHERE f.salario = (
	SELECT MAX(f2.salario) FROM funcionario f2
);

# e) Funcionários com cargo "Gerente"
CREATE VIEW vw_gerentes_departamentos AS
SELECT d.nome_departamento, f.nome_funcionario
FROM departamento d
JOIN funcionario f ON d.id_departamento = f.id_departamento
WHERE f.cargo = 'Gerente';


# Questão 5
# Usuário com acesso limitado
CREATE USER 'funcionario'@'localhost' IDENTIFIED BY '1';
GRANT SELECT ON empresa.funcionario TO 'funcionario'@'localhost';
GRANT SELECT ON empresa.departamento TO 'funcionario'@'localhost';

# Usuário com acesso completo
CREATE USER 'gerente'@'localhost' IDENTIFIED BY '1';
GRANT ALL PRIVILEGES ON empresa.* TO 'gerente'@'localhost';
