CREATE TABLE consertos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data_entrada VARCHAR(100) NOT NULL,
    data_saida VARCHAR(100),

    -- Campos embutidos de Mecanico
    mecanico_nome VARCHAR(100) NOT NULL,
    mecanico_anos_experiencia INT NOT NULL,

    -- Campos embutidos de Veiculo
    veiculo_marca VARCHAR(100) NOT NULL,
    veiculo_modelo VARCHAR(100) NOT NULL,
    veiculo_ano VARCHAR(4) NOT NULL
);