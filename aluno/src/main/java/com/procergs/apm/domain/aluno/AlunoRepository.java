package com.procergs.apm.domain.aluno;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Sort;
import io.quarkus.panache.common.Sort.Direction;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class AlunoRepository implements PanacheRepository<AlunoEntity> {

    public List<AlunoEntity> listaPaginadoComOrdenacao(int pagina, int tamanhoPagina, boolean asc) {
        PanacheQuery<AlunoEntity> alunosQuery =
                findAll(Sort.by("nomeAlu", asc ? Direction.Ascending : Direction.Descending))
                        .page(pagina - 1, tamanhoPagina);
        return alunosQuery.list();
    }

    // A partir daqui exemplos variados de queries
    public AlunoEntity consulta(long id) {
        return findById(id);
    }

    public Optional<AlunoEntity> consultaOptional(long id) {
        return findByIdOptional(id);
    }

    public List<AlunoEntity> listar() {
        return listAll();
    }

    public Stream<AlunoEntity> listarStream() {
        return streamAll();
    }

    public List<AlunoEntity> listarPorNomeAluno(String nomeAlu) {
        return list("nomeAlu", nomeAlu);
    }

    public long conta() {
        return count();
    }

    public long contaPorVersao(long versao) {
        return count("versao", versao);
    }

    public long apagarTudo() {
        return deleteAll();
    }

    public long apagarPorVersao(long versao) {
        return delete("versao", versao);
    }

    public boolean apagarPorId(long id) {
        return deleteById(id);
    }

    public int atualizaVersao(long id) {
        return update("versao = 1 where nomeAlu = ?1", "Teste");
    }

    /*
     * Exemplo de consulta filtrando por versão com ordenação multipla
     */
    public List<AlunoEntity> listaMultiplaOrdenacaoPorVersao(List<String> campos, Long versao) {
        if (campos == null || campos.isEmpty()) {
            return listAll();
        }
        Sort sort = Sort.by(campos.stream().toArray(String[]::new));
        return list("versao", sort, versao);
    }

    /*
     * Exemplo de consulta com filtros, ordenação e paginação utilizando CriteriaQuery
     */
    public List<AlunoEntity> listaPaginadaComFiltrosOrdenacao(int pagina, int tamanhoPagina,
            boolean asc, String nome, String matricula, String propriedade) {

        CriteriaBuilder criteriaBuilder = getEntityManager().getCriteriaBuilder();
        CriteriaQuery<AlunoEntity> query = criteriaBuilder.createQuery(AlunoEntity.class);
        Root<AlunoEntity> root = query.from(AlunoEntity.class);

        List<Predicate> predicates = new ArrayList<>();

        if (nome != null) {
            predicates.add(criteriaBuilder.equal(root.get("nome"), nome));
        }
        if (matricula != null) {
            predicates.add(criteriaBuilder.equal(root.get("matricula"), matricula));
        }

        query.where(predicates.toArray(Predicate[]::new));

        Order ordem = Optional.ofNullable(propriedade)
                .map(prop -> asc ? criteriaBuilder.asc(root.get((String) prop))
                        : criteriaBuilder.desc(root.get(propriedade)))
                .orElse(null);


        if (ordem != null) {
            query.orderBy(ordem);
        }

        TypedQuery<AlunoEntity> typedQuery = getEntityManager().createQuery(query);

        typedQuery.setFirstResult((pagina - 1) * tamanhoPagina);
        typedQuery.setMaxResults(tamanhoPagina);

        return typedQuery.getResultList();
    }

    /*
     * Exemplo de consulta filtrando por nomeAlu utilizando NamedQuery
     */
    public AlunoEntity consultaPorNome(String nome) {
        return find("#AlunoEntity.consultaPorNome", nome).firstResult();
    }

}
