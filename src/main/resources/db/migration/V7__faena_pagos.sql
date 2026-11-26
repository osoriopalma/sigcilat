create table if not exists faena_pago (
    id bigserial primary key,
    faena_registro_id bigint not null references faena_registro(id) on delete cascade,
    monto numeric(12, 2) not null,
    fecha_pago timestamp not null default now(),
    folio_recibo varchar(50),
    observaciones text
);
create index if not exists idx_faena_pago_registro on faena_pago(faena_registro_id);