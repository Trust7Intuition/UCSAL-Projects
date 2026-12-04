
package sip;

import java.util.Scanner;
import java.time.LocalDate;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        InvestigadorDAO investigadorDAO = new InvestigadorDAO();
        CasoDAO casoDAO = new CasoDAO();
        SuspeitoDAO suspeitoDAO = new SuspeitoDAO();
        VitimaDAO vitimaDAO = new VitimaDAO();
        EvidenciaDAO evidenciaDAO = new EvidenciaDAO();

        InvestigadorCasoDAO investigadorCasoDAO = new InvestigadorCasoDAO();
        CasoSuspeitoDAO casoSuspeitoDAO = new CasoSuspeitoDAO();
        CasoVitimaDAO casoVitimaDAO = new CasoVitimaDAO();

        ResumoCasoDAO resumoCasoDAO = new ResumoCasoDAO();
        FuncaoCasoDAO funcaoCasoDAO = new FuncaoCasoDAO();
        ProcedureCasoDAO procedureCasoDAO = new ProcedureCasoDAO();

        int opcao;

        do {
            System.out.println("\n================================");
            System.out.println("          SISTEMA SIP");
            System.out.println("================================");
            System.out.println("1 - Gerenciar Investigadores");
            System.out.println("2 - Gerenciar Casos");
            System.out.println("3 - Gerenciar Suspeitos");
            System.out.println("4 - Gerenciar Vítimas");
            System.out.println("5 - Gerenciar Evidências");
            System.out.println("6 - Gerenciar Investigadores por Caso");
            System.out.println("7 - Gerenciar Suspeitos por Caso");
            System.out.println("8 - Gerenciar Vítimas por Caso");
            System.out.println("9 - Resumo dos Casos");
            System.out.println("10 - Consultar dias desde a abertura");
            System.out.println("11 - Atualizar status de um caso");
            System.out.println("0 - Sair");
            System.out.println("================================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1: {
                    System.out.println("\n=== GERENCIAR INVESTIGADORES ===");
                    System.out.println("1 - Cadastrar investigador");
                    System.out.println("2 - Listar investigadores");
                    System.out.println("3 - Atualizar investigador");
                    System.out.println("4 - Excluir investigador");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoInvestigador = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoInvestigador) {
                        case 1: {
                            System.out.print("Nome: ");
                            String nome = scanner.nextLine();

                            System.out.print("Cargo: ");
                            String cargo = scanner.nextLine();

                            System.out.print("Status (Ativo/Inativo): ");
                            String status = scanner.nextLine();

                            investigadorDAO.cadastrarInvestigador(nome, cargo, status);
                            break;
                        }

                        case 2:
                            investigadorDAO.listarInvestigadores();
                            break;

                        case 3: {
                            System.out.print("ID: ");
                            int idAtualizar = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo cargo: ");
                            String novoCargo = scanner.nextLine();

                            System.out.print("Novo status: ");
                            String novoStatus = scanner.nextLine();

                            investigadorDAO.atualizarInvestigador(
                                idAtualizar, novoCargo, novoStatus
                            );
                            break;
                        }

                        case 4: {
                            System.out.print("ID: ");
                            int idExcluir = scanner.nextInt();

                            investigadorDAO.excluirInvestigador(idExcluir);
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 2: {
                    System.out.println("\n=== GERENCIAR CASOS ===");
                    System.out.println("1 - Cadastrar caso");
                    System.out.println("2 - Listar casos");
                    System.out.println("3 - Atualizar caso");
                    System.out.println("4 - Excluir caso");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoCaso = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoCaso) {
                        case 1: {
                            System.out.print("Título: ");
                            String titulo = scanner.nextLine();

                            System.out.print("Data (AAAA-MM-DD): ");
                            String dataTexto = scanner.nextLine();

                            System.out.print("Status: ");
                            String statusCaso = scanner.nextLine();

                            casoDAO.cadastrarCaso(
                                titulo,
                                LocalDate.parse(dataTexto),
                                statusCaso
                            );
                            break;
                        }

                        case 2:
                            casoDAO.listarCasos();
                            break;

                        case 3: {
                            System.out.print("ID do caso: ");
                            int idCaso = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo título: ");
                            String novoTitulo = scanner.nextLine();

                            System.out.print("Novo status: ");
                            String novoStatusCaso = scanner.nextLine();

                            casoDAO.atualizarCaso(
                                idCaso, novoTitulo, novoStatusCaso
                            );
                            break;
                        }

                        case 4: {
                            System.out.print("ID do caso: ");
                            int idExcluirCaso = scanner.nextInt();

                            casoDAO.excluirCaso(idExcluirCaso);
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 3: {
                    System.out.println("\n=== GERENCIAR SUSPEITOS ===");
                    System.out.println("1 - Cadastrar suspeito");
                    System.out.println("2 - Listar suspeitos");
                    System.out.println("3 - Atualizar suspeito");
                    System.out.println("4 - Excluir suspeito");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoSuspeito = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoSuspeito) {
                        case 1: {
                            System.out.print("Nome: ");
                            String nomeSuspeito = scanner.nextLine();

                            System.out.print("CPF (ou deixe vazio): ");
                            String cpfSuspeito = scanner.nextLine();

                            if (cpfSuspeito.trim().isEmpty()) {
                                cpfSuspeito = null;
                            }

                            System.out.print("Data de nascimento (AAAA-MM-DD): ");
                            String nascimentoTexto = scanner.nextLine();

                            suspeitoDAO.cadastrarSuspeito(
                                nomeSuspeito,
                                cpfSuspeito,
                                LocalDate.parse(nascimentoTexto)
                            );
                            break;
                        }

                        case 2:
                            suspeitoDAO.listarSuspeitos();
                            break;

                        case 3: {
                            System.out.print("ID do suspeito: ");
                            int idAtualizarSuspeito = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo nome: ");
                            String novoNomeSuspeito = scanner.nextLine();

                            System.out.print("Novo CPF (ou deixe vazio): ");
                            String novoCpfSuspeito = scanner.nextLine();

                            if (novoCpfSuspeito.trim().isEmpty()) {
                                novoCpfSuspeito = null;
                            }

                            suspeitoDAO.atualizarSuspeito(
                                idAtualizarSuspeito,
                                novoNomeSuspeito,
                                novoCpfSuspeito
                            );
                            break;
                        }

                        case 4: {
                            System.out.print("ID do suspeito: ");
                            int idExcluirSuspeito = scanner.nextInt();

                            suspeitoDAO.excluirSuspeito(idExcluirSuspeito);
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 4: {
                    System.out.println("\n=== GERENCIAR VÍTIMAS ===");
                    System.out.println("1 - Cadastrar vítima");
                    System.out.println("2 - Listar vítimas");
                    System.out.println("3 - Atualizar vítima");
                    System.out.println("4 - Excluir vítima");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoVitima = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoVitima) {
                        case 1: {
                            System.out.print("Nome: ");
                            String nomeVitima = scanner.nextLine();

                            System.out.print("CPF (ou deixe vazio): ");
                            String cpfVitima = scanner.nextLine();

                            if (cpfVitima.trim().isEmpty()) {
                                cpfVitima = null;
                            }

                            System.out.print("Contato: ");
                            String contatoVitima = scanner.nextLine();

                            vitimaDAO.cadastrarVitima(
                                nomeVitima, cpfVitima, contatoVitima
                            );
                            break;
                        }

                        case 2:
                            vitimaDAO.listarVitimas();
                            break;

                        case 3: {
                            System.out.print("ID da vítima: ");
                            int idAtualizarVitima = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo nome: ");
                            String novoNomeVitima = scanner.nextLine();

                            System.out.print("Novo CPF (ou deixe vazio): ");
                            String novoCpfVitima = scanner.nextLine();

                            if (novoCpfVitima.trim().isEmpty()) {
                                novoCpfVitima = null;
                            }

                            System.out.print("Novo contato: ");
                            String novoContatoVitima = scanner.nextLine();

                            vitimaDAO.atualizarVitima(
                                idAtualizarVitima,
                                novoNomeVitima,
                                novoCpfVitima,
                                novoContatoVitima
                            );
                            break;
                        }

                        case 4: {
                            System.out.print("ID da vítima: ");
                            int idExcluirVitima = scanner.nextInt();

                            vitimaDAO.excluirVitima(idExcluirVitima);
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("\n=== GERENCIAR EVIDÊNCIAS ===");
                    System.out.println("1 - Cadastrar evidência");
                    System.out.println("2 - Listar evidências");
                    System.out.println("3 - Atualizar evidência");
                    System.out.println("4 - Excluir evidência");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoEvidencia = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoEvidencia) {
                        case 1: {
                            System.out.print("Código de tombamento: ");
                            String codigo = scanner.nextLine();

                            System.out.print("Descrição: ");
                            String descricao = scanner.nextLine();

                            System.out.print("Data da coleta (AAAA-MM-DD): ");
                            LocalDate dataColeta = LocalDate.parse(scanner.nextLine());

                            System.out.print("ID do caso: ");
                            int idCasoEvidencia = scanner.nextInt();

                            evidenciaDAO.cadastrarEvidencia(
                                codigo, descricao, dataColeta, idCasoEvidencia
                            );
                            break;
                        }

                        case 2:
                            evidenciaDAO.listarEvidencias();
                            break;

                        case 3: {
                            System.out.print("ID da evidência: ");
                            int idAtualizarEvidencia = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo código de tombamento: ");
                            String novoCodigo = scanner.nextLine();

                            System.out.print("Nova descrição: ");
                            String novaDescricao = scanner.nextLine();

                            System.out.print("Nova data da coleta (AAAA-MM-DD): ");
                            LocalDate novaDataColeta = LocalDate.parse(scanner.nextLine());

                            System.out.print("Novo ID do caso: ");
                            int novoIdCaso = scanner.nextInt();

                            evidenciaDAO.atualizarEvidencia(
                                idAtualizarEvidencia,
                                novoCodigo,
                                novaDescricao,
                                novaDataColeta,
                                novoIdCaso
                            );
                            break;
                        }

                        case 4: {
                            System.out.print("ID da evidência: ");
                            int idExcluirEvidencia = scanner.nextInt();

                            evidenciaDAO.excluirEvidencia(idExcluirEvidencia);
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 6: {
                    System.out.println("\n=== GERENCIAR INVESTIGADORES POR CASO ===");
                    System.out.println("1 - Cadastrar associação");
                    System.out.println("2 - Listar associações");
                    System.out.println("3 - Excluir associação");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoInvestigadorCaso = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoInvestigadorCaso) {
                        case 1: {
                            System.out.print("ID do investigador: ");
                            int idNovoInvestigador = scanner.nextInt();

                            System.out.print("ID do caso: ");
                            int idNovoCasoInvestigador = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Data da atribuição (AAAA-MM-DD): ");
                            LocalDate dataAtribuicao = LocalDate.parse(scanner.nextLine());

                            investigadorCasoDAO.cadastrarAssociacao(
                                idNovoInvestigador,
                                idNovoCasoInvestigador,
                                dataAtribuicao
                            );
                            break;
                        }

                        case 2:
                            investigadorCasoDAO.listarAssociacoes();
                            break;

                        case 3: {
                            System.out.print("ID do investigador: ");
                            int idExcluirInvestigadorCaso = scanner.nextInt();

                            System.out.print("ID do caso: ");
                            int idExcluirCasoInvestigador = scanner.nextInt();

                            investigadorCasoDAO.excluirAssociacao(
                                idExcluirInvestigadorCaso,
                                idExcluirCasoInvestigador
                            );
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 7: {
                    System.out.println("\n=== GERENCIAR SUSPEITOS POR CASO ===");
                    System.out.println("1 - Cadastrar suspeito no caso");
                    System.out.println("2 - Listar suspeitos por caso");
                    System.out.println("3 - Atualizar status da investigação");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoCasoSuspeito = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoCasoSuspeito) {
                        case 1: {
                            System.out.print("ID do caso: ");
                            int idNovoCasoSuspeito = scanner.nextInt();

                            System.out.print("ID do suspeito: ");
                            int idNovoSuspeito = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Status da investigação: ");
                            String statusInvestigacao = scanner.nextLine();

                            casoSuspeitoDAO.cadastrarSuspeitoPorCaso(
                                idNovoCasoSuspeito,
                                idNovoSuspeito,
                                statusInvestigacao
                            );
                            break;
                        }

                        case 2:
                            casoSuspeitoDAO.listarSuspeitosPorCaso();
                            break;

                        case 3: {
                            System.out.print("ID do caso: ");
                            int idCasoAtualizarSuspeito = scanner.nextInt();

                            System.out.print("ID do suspeito: ");
                            int idSuspeitoAtualizar = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo status da investigação: ");
                            String novoStatusInvestigacao = scanner.nextLine();

                            casoSuspeitoDAO.atualizarStatusInvestigacao(
                                idCasoAtualizarSuspeito,
                                idSuspeitoAtualizar,
                                novoStatusInvestigacao
                            );
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 8: {
                    System.out.println("\n=== GERENCIAR VÍTIMAS POR CASO ===");
                    System.out.println("1 - Cadastrar vítima no caso");
                    System.out.println("2 - Listar vítimas por caso");
                    System.out.println("3 - Atualizar tipo de dano");
                    System.out.println("0 - Voltar ao menu");
                    System.out.print("Escolha: ");

                    int opcaoCasoVitima = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoCasoVitima) {
                        case 1: {
                            System.out.print("ID do caso: ");
                            int idNovoCasoVitima = scanner.nextInt();

                            System.out.print("ID da vítima: ");
                            int idNovaVitima = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Tipo de dano: ");
                            String tipoDano = scanner.nextLine();

                            casoVitimaDAO.cadastrarVitimaPorCaso(
                                idNovoCasoVitima,
                                idNovaVitima,
                                tipoDano
                            );
                            break;
                        }

                        case 2:
                            casoVitimaDAO.listarVitimasPorCaso();
                            break;

                        case 3: {
                            System.out.print("ID do caso: ");
                            int idCasoAtualizarVitima = scanner.nextInt();

                            System.out.print("ID da vítima: ");
                            int idVitimaAtualizar = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Novo tipo de dano: ");
                            String novoTipoDano = scanner.nextLine();

                            casoVitimaDAO.atualizarTipoDano(
                                idCasoAtualizarVitima,
                                idVitimaAtualizar,
                                novoTipoDano
                            );
                            break;
                        }

                        case 0:
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                    break;
                }

                case 9:
                    resumoCasoDAO.listarResumoCasos();
                    break;

                case 10: {
                    System.out.print("Digite o ID do caso: ");
                    int idConsulta = scanner.nextInt();

                    funcaoCasoDAO.consultarDiasDesdeAbertura(idConsulta);
                    break;
                }

                case 11: {
                    System.out.print("Digite o ID do caso: ");
                    int idProcedimento = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Novo status (Em Aberto, Solucionado ou Arquivado): ");
                    String novoStatusProcedimento = scanner.nextLine();

                    procedureCasoDAO.atualizarStatusCaso(
                        idProcedimento, novoStatusProcedimento
                    );
                    break;
                }

                case 0:
                    System.out.println("Sistema SIP finalizado!");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}
