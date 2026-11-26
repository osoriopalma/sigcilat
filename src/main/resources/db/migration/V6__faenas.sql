create table if not exists faena (
    id bigserial primary key,
    fecha date not null,
    titulo varchar(120) not null,
    descripcion text,
    costo numeric(12, 2),
    activa boolean not null default true
);
create table if not exists faena_registro (
    id bigserial primary key,
    faena_id bigint not null references faena(id) on delete cascade,
    ciudadano_id bigint not null references ciudadano(id) on delete cascade,
    estado varchar(20) not null default 'PENDIENTE',
    fecha_cumplimiento timestamp,
    monto_pagado numeric(12, 2),
    folio_recibo varchar(50),
    observaciones text,
    unique (faena_id, ciudadano_id)
);
create index if not exists idx_faena_registro_faena on faena_registro(faena_id);
create index if not exists idx_faena_registro_ciudadano on faena_registro(ciudadano_id);