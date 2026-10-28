-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema Imobiliaria
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema Imobiliaria
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `Imobiliaria` DEFAULT CHARACTER SET utf8 ;
USE `Imobiliaria` ;

-- -----------------------------------------------------
-- Table `Imobiliaria`.`cliente`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Imobiliaria`.`cliente` (
  `id_cliente` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(45) NULL,
  `telefone` VARCHAR(45) NULL,
  `email` VARCHAR(45) NULL,
  `cpf` VARCHAR(45) NULL,
  PRIMARY KEY (`id_cliente`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Imobiliaria`.`proprietario`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Imobiliaria`.`proprietario` (
  `id_proprietario` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(45) NULL,
  `telefone` VARCHAR(45) NULL,
  PRIMARY KEY (`id_proprietario`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Imobiliaria`.`imovel`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Imobiliaria`.`imovel` (
  `id_imovel` INT NOT NULL AUTO_INCREMENT,
  `tipo_imovel` VARCHAR(45) NULL,
  `endereco` VARCHAR(45) NULL,
  `id_proprietario` INT NOT NULL,
  PRIMARY KEY (`id_imovel`),
  INDEX `fk_imovel_proprietario1_idx` (`id_proprietario` ASC) VISIBLE,
  CONSTRAINT `fk_imovel_proprietario1`
    FOREIGN KEY (`id_proprietario`)
    REFERENCES `Imobiliaria`.`proprietario` (`id_proprietario`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Imobiliaria`.`aluguel`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Imobiliaria`.`aluguel` (
  `id_aluguel` INT NOT NULL AUTO_INCREMENT,
  `valor` DECIMAL(6,2) NULL,
  `data_entrada` DATE NULL,
  `data_saida` DATE NULL,
  `cliente_id_cliente` INT NOT NULL,
  PRIMARY KEY (`id_aluguel`),
  INDEX `fk_aluguel_cliente1_idx` (`cliente_id_cliente` ASC) VISIBLE,
  CONSTRAINT `fk_aluguel_cliente1`
    FOREIGN KEY (`cliente_id_cliente`)
    REFERENCES `Imobiliaria`.`cliente` (`id_cliente`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Imobiliaria`.`pagamento`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Imobiliaria`.`pagamento` (
  `id_pagamento` INT NOT NULL AUTO_INCREMENT,
  `valor` DECIMAL(6,2) NULL,
  `forma_pag` VARCHAR(45) NULL,
  `status` VARCHAR(45) NULL,
  `data_vencimento` DATE NULL,
  `data_pagamento` DATE NULL,
  `id_aluguel` INT NOT NULL,
  PRIMARY KEY (`id_pagamento`),
  INDEX `fk_pagamento_aluguel1_idx` (`id_aluguel` ASC) VISIBLE,
  CONSTRAINT `fk_pagamento_aluguel1`
    FOREIGN KEY (`id_aluguel`)
    REFERENCES `Imobiliaria`.`aluguel` (`id_aluguel`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `Imobiliaria`.`imovel_aluguel`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `Imobiliaria`.`imovel_aluguel` (
  `id_imovel` INT NOT NULL,
  `id_aluguel` INT NOT NULL,
  PRIMARY KEY (`id_imovel`, `id_aluguel`),
  INDEX `fk_imovel_has_aluguel_aluguel1_idx` (`id_aluguel` ASC) VISIBLE,
  INDEX `fk_imovel_has_aluguel_imovel1_idx` (`id_imovel` ASC) VISIBLE,
  CONSTRAINT `fk_imovel_has_aluguel_imovel1`
    FOREIGN KEY (`id_imovel`)
    REFERENCES `Imobiliaria`.`imovel` (`id_imovel`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_imovel_has_aluguel_aluguel1`
    FOREIGN KEY (`id_aluguel`)
    REFERENCES `Imobiliaria`.`aluguel` (`id_aluguel`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
