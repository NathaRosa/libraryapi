package io.github.natharosa.libraryapi.service;

import io.github.natharosa.libraryapi.model.Autor;
import io.github.natharosa.libraryapi.model.GeneroLivro;
import io.github.natharosa.libraryapi.model.Livro;
import io.github.natharosa.libraryapi.repository.AutorRepository;
import io.github.natharosa.libraryapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Transactional
    public void atualizacaoSemAtualizar() {
        var livro = livroRepository
                .findById(UUID.fromString("d537393f-c3ce-4fbb-8913-127e4d1b556b"))
                .orElse(null);

        livro.setDataPublicacao(LocalDate.of(2024, 6, 1));
    }

    @Transactional
    public void executar() {
        // salva o autor
        Autor autor = new Autor();
        autor.setNome("Natharos");
        autor.setNacionalidade("Brasileiro");
        autor.setDataNascimento(LocalDate.of(1951, 1, 1));

        autorRepository.save(autor);

        // salva o livro
        Livro livro = new Livro();
        livro.setIsbn("123456789");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("Terceiro Livro");
        livro.setDataPublicacao(LocalDate.of(1951, 1, 31));

        livro.setAutor(autor);

        livroRepository.save(livro);

        if(autor.getNome().equals("Natharos")){
            throw new RuntimeException("Rollback!");
        }
    }
}
