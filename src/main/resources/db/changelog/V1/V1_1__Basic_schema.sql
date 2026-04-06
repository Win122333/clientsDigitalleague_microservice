create table client_account(
    id BIGSERIAL primary key,
    full_name text not null,
    gender varchar(1),
    status varchar(20),
    create_dttm TIMESTAMPTZ not null,
    modify_dttm TIMESTAMPTZ not null
)