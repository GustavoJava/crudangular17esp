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


