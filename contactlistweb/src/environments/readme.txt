dica de uso
Para rodar no localhost: Mantenha o valor do environment.development.ts
como http://localhost:8080/api e execute ng serve.

Para rodar no celular (rede local):
Altere a URL do environment.development.ts para o
seu IP ([http://192.168.100.4:8080/api](http://192.168.100.4:8080/api)) e
execute
ng serve --host 0.0.0.0

cep:
https://viacep.com.br/ws/01001000/json/
===============================================
https://gemini.google.com/app/77aaa12ce94925ef

--======================= SQL ===================

Select
 c.id, c.name, c.email,
 e.id, e.localidade,e.bairro,e.logradouro,
e.estado, e.uf
from Contact c
inner join Endereco e
on c.endereco_id = e.id;

--=============================================
-- 1. Inserir endereços (IDs gerados automaticamente pelo banco)
INSERT INTO endereco (
    cep, logradouro, complemento, unidade, bairro,
    localidade, uf, estado, regiao, ibge, gia, ddd, siafi
) VALUES
    ('01001-000', 'Praça da Sé', 'lado ímpar', '', 'Sé', 'São Paulo', 'SP', 'São Paulo', 'Sudeste', '3550308', '1004', '11', '7107'),
    ('80010-000', 'Rua José Loureiro', 'apto 2205', '', 'Centro', 'Curitiba', 'PR', 'Paraná', 'Sul', '4106902', '', '41', '7535'),
    ('70040-010', 'SBN Quadra 1', 'bloco A', '', 'Asa Norte', 'Brasília', 'DF', 'Distrito Federal', 'Centro-Oeste', '5300108', '', '61', '9701'),
    ('40015-000', 'Largo do Pelourinho', 'Casa 12', '', 'Pelourinho', 'Salvador', 'BA', 'Bahia', 'Nordeste', '2927408', NULL, '71', '3455'),
    ('66010-000', 'Avenida Presidente Vargas', 'até 379/380', '', 'Campina', 'Belém', 'PA', 'Pará', 'Norte', '1501402', '', '91', '0427'),
    ('74115-010', 'Praça Doutor Alfredo Alves Lopes de Morais', 'Sala 105', '', 'Setor Oeste', 'Goiânia', 'GO', 'Goiás', 'Centro-Oeste', '5208707', '', '62', '9373'),
    ('44002-005', 'Rua Marechal Deodoro', 'Sala 202', '', 'Centro', 'Feira de Santana', 'BA', 'Bahia', 'Nordeste', '2910800', NULL, '75', '3515'),
    ('40140-110', 'Avenida Sete de Setembro', 'de 3579 ao fim - lado ímpar', '', 'Barra', 'Salvador', 'BA', 'Bahia', 'Nordeste', '2927408', '', '71', '3849');

-- 2. Inserir contatos vinculando cada endereco_id por CEP + complemento (sem ID fixo)
INSERT INTO contact (
    name, email, created_at, endereco_id
)
SELECT
    v.name,
    v.email,
    v.created_at,
    e.id
FROM (
    VALUES
        ('Bruno Mendes Lima', 'bruno.lima@email.com', TIMESTAMP '2026-12-27 15:51:08.271837', '01001-000', 'lado ímpar'),
        ('Camila Fernandes', 'camila.fernandes@email.com', TIMESTAMP '2026-12-27 15:51:30.320933', '80010-000', 'apto 2205'),
        ('Gabriel Duarte', 'gabriel.duarte@email.com', TIMESTAMP '2026-12-27 15:51:52.600127', '70040-010', 'bloco A'),
        ('Juliana Santos', 'juliana.santos@email.com', TIMESTAMP '2026-12-27 15:52:10.199502', '40015-000', 'Casa 12'),
        ('Larissa Mendes', 'larissa.mendes@email.com', TIMESTAMP '2026-12-27 15:52:33.052656', '66010-000', 'até 379/380'),
        ('Marcos Mendes Rocha', 'marcos.rocha@email.com', TIMESTAMP '2026-12-27 15:52:57.264500', '74115-010', 'Sala 105'),
        ('Vanessa Martins Dias', 'vanessa.dias@email.com', TIMESTAMP '2026-12-27 15:56:24.471554', '44002-005', 'Sala 202'),
        ('Diego Monteiro Cruz', 'diego.cruz@email.com', TIMESTAMP '2026-12-27 15:56:52.425318', '40140-110', 'de 3579 ao fim - lado ímpar')
) AS v(name, email, created_at, cep, complemento)
JOIN endereco e
  ON e.cep = v.cep
 AND e.complemento = v.complemento;
