package br.edu.univille.poo.catalogo.config;

import br.edu.univille.poo.catalogo.model.*;
import br.edu.univille.poo.catalogo.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Component
public class DadosIniciais implements CommandLineRunner {

    private GeneroRepository generoRepository;
    private TituloRepository tituloRepository;
    private UsuarioRepository usuarioRepository;
    private AvaliacaoRepository avaliacaoRepository;

    private Map<String, Genero> generos = new HashMap<>();
    private Map<String, Titulo> titulos = new HashMap<>();

    public DadosIniciais(GeneroRepository generoRepository,
                         TituloRepository tituloRepository,
                         UsuarioRepository usuarioRepository,
                         AvaliacaoRepository avaliacaoRepository) {
        this.generoRepository = generoRepository;
        this.tituloRepository = tituloRepository;
        this.usuarioRepository = usuarioRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    @Override
    public void run(String... args) {
        if (generoRepository.count() == 0) {
            cadastrarExemplos();
        }
    }

    private void cadastrarExemplos() {

        for (String nome : new String[]{"Ficção científica", "Drama", "Ação", "Aventura", "Comédia",
                "Animação", "Suspense", "Terror", "Fantasia", "Crime"}) {
            Genero genero = new Genero();
            genero.setNome(nome);
            generos.put(nome, generoRepository.save(genero));
        }

        titulo("Interestelar", TipoTitulo.FILME, 2014, "Christopher Nolan",
                "Em um futuro em que a Terra enfrenta uma crise ambiental e alimentar, Cooper, um ex-piloto da NASA, é convocado para uma missão espacial em busca de um planeta habitável. A viagem coloca em jogo o futuro da humanidade e o vínculo entre Cooper e sua filha.",
                "Ficção científica", "Drama", "Aventura");
        titulo("A Origem", TipoTitulo.FILME, 2010, "Christopher Nolan",
                "Dom Cobb é especialista em invadir sonhos para roubar segredos do subconsciente. Ele recebe uma missão diferente: implantar uma ideia na mente de um alvo. Para realizá-la, precisa montar uma equipe e enfrentar os riscos de um mundo em que realidade e sonho se confundem.",
                "Ficção científica", "Ação", "Suspense");
        titulo("Gravidade", TipoTitulo.FILME, 2013, "Alfonso Cuarón",
                "Durante uma missão de manutenção no espaço, a destruição de um ônibus espacial deixa a médica e astronauta Ryan Stone e o veterano Matt Kowalski à deriva. Isolados e com recursos limitados, eles precisam encontrar uma maneira de sobreviver e voltar à Terra.",
                "Ficção científica", "Suspense");
        titulo("Perdido em Marte", TipoTitulo.FILME, 2015, "Ridley Scott",
                "Após uma tempestade em Marte, o astronauta Mark Watney é dado como morto e acaba abandonado no planeta. Com poucos suprimentos e sem comunicação com a Terra, ele usa conhecimento científico, criatividade e perseverança para continuar vivo enquanto uma missão de resgate é planejada.",
                "Ficção científica", "Aventura", "Drama");
        titulo("A Chegada", TipoTitulo.FILME, 2016, "Denis Villeneuve",
                "Quando misteriosas naves alienígenas aparecem em diferentes partes do mundo, a linguista Louise Banks é recrutada para tentar estabelecer comunicação com os visitantes. Enquanto a tensão internacional cresce, ela busca compreender a linguagem dos seres e o propósito de sua chegada.",
                "Ficção científica", "Drama");
        titulo("Duna", TipoTitulo.FILME, 2021, "Denis Villeneuve",
                "Paul Atreides acompanha sua família até Arrakis, um planeta desértico que concentra a valiosa especiaria melange. Em meio a disputas políticas, traições e conflitos pelo controle do planeta, Paul começa a descobrir seu lugar em um destino muito maior.",
                "Ficção científica", "Aventura");
        titulo("Matrix", TipoTitulo.FILME, 1999, "Lana e Lilly Wachowski",
                "Thomas Anderson, um programador conhecido como Neo, descobre que a realidade que conhece é uma simulação criada por máquinas. Com a ajuda de um grupo de rebeldes, ele passa a questionar tudo o que acreditava saber e luta para compreender seu papel na guerra pela liberdade humana.",
                "Ficção científica", "Ação");
        titulo("O Senhor dos Anéis: A Sociedade do Anel", TipoTitulo.FILME, 2001, "Peter Jackson",
                "Quando descobre que herdou um anel capaz de dar poder absoluto ao Senhor do Escuro, Frodo Bolseiro parte em uma jornada para destruí-lo. Ao lado de companheiros de diferentes povos, forma-se a Sociedade do Anel, que precisa atravessar a Terra-média enfrentando perigos crescentes.",
                "Fantasia", "Aventura");
        titulo("Toy Story", TipoTitulo.FILME, 1995, "John Lasseter",
                "Woody, o brinquedo favorito de Andy, vê sua posição ameaçada quando o garoto ganha Buzz Lightyear, um boneco espacial cheio de recursos. A rivalidade entre os dois dá lugar a uma aventura em que precisam cooperar para encontrar o caminho de volta para casa.",
                "Animação", "Comédia", "Aventura");
        titulo("Divertida Mente", TipoTitulo.FILME, 2015, "Pete Docter",
                "Dentro da mente da jovem Riley, cinco emoções — Alegria, Tristeza, Medo, Raiva e Nojinho — trabalham para ajudá-la a lidar com a vida. Quando uma mudança de cidade provoca confusão na central de controle, Alegria e Tristeza precisam encontrar o caminho de volta e aprender a importância de todas as emoções.",
                "Animação", "Comédia", "Drama");
        titulo("O Poderoso Chefão", TipoTitulo.FILME, 1972, "Francis Ford Coppola",
                "Don Vito Corleone comanda uma poderosa família mafiosa em Nova York. Quando uma tentativa de assassinato desencadeia uma disputa entre organizações criminosas, seu filho Michael, inicialmente afastado dos negócios da família, é gradualmente atraído para o centro do poder e da violência.",
                "Crime", "Drama");
        titulo("Parasita", TipoTitulo.FILME, 2019, "Bong Joon-ho",
                "A família Kim, que vive em condições precárias, consegue se infiltrar gradualmente na rotina de uma família rica ao assumir diferentes empregos em sua casa. O plano parece funcionar, mas uma descoberta inesperada revela tensões e segredos que transformam a situação em um confronto imprevisível.",
                "Suspense", "Drama", "Comédia");
        titulo("Corra!", TipoTitulo.FILME, 2017, "Jordan Peele",
                "Chris, um jovem negro, acompanha sua namorada Rose para conhecer a família dela. O comportamento excessivamente acolhedor dos anfitriões e situações cada vez mais estranhas despertam sua desconfiança. Ao investigar o que está acontecendo, Chris percebe que corre um perigo muito maior do que imaginava.",
                "Terror", "Suspense");
        titulo("Batman: O Cavaleiro das Trevas", TipoTitulo.FILME, 2008, "Christopher Nolan",
                "Batman, o tenente Gordon e o promotor Harvey Dent tentam combater o crime organizado em Gotham. A chegada do Coringa, um criminoso imprevisível que busca mergulhar a cidade no caos, coloca os heróis diante de escolhas morais extremas.",
                "Ação", "Crime", "Drama");
        titulo("Stranger Things", TipoTitulo.SERIE, 2016, "Irmãos Duffer",
                "Na cidade de Hawkins, o desaparecimento de um garoto leva seus amigos e familiares a descobrir experimentos secretos, forças sobrenaturais e uma dimensão ameaçadora. A chegada de uma menina com habilidades especiais aproxima o grupo de respostas — e de novos perigos.",
                "Ficção científica", "Terror", "Drama");
        titulo("Dark", TipoTitulo.SERIE, 2017, "Baran bo Odar",
                "Na pequena cidade alemã de Winden, o desaparecimento de crianças expõe segredos de quatro famílias e acontecimentos que atravessam gerações. À medida que passado, presente e futuro se conectam, os moradores tentam compreender um mistério que desafia a própria noção de tempo.",
                "Ficção científica", "Suspense", "Drama");
        titulo("Breaking Bad", TipoTitulo.SERIE, 2008, "Vince Gilligan",
                "Após receber um diagnóstico grave, o professor de química Walter White decide produzir metanfetamina para garantir o futuro financeiro de sua família. Com a ajuda do antigo aluno Jesse Pinkman, ele entra no mundo do crime e passa por uma transformação cada vez mais perigosa.",
                "Crime", "Drama", "Suspense");
        titulo("The Office", TipoTitulo.SERIE, 2005, "Greg Daniels",
                "Em formato de falso documentário, a série acompanha o cotidiano dos funcionários de uma filial da empresa de papel Dunder Mifflin. Sob a liderança do gerente Michael Scott, situações comuns de escritório se transformam em momentos constrangedores, absurdos e cômicos.",
                "Comédia");

        Usuario ana = usuario("Ana Souza", "ana@email.com");
        Usuario bruno = usuario("Bruno Lima", "bruno@email.com");
        Usuario carla = usuario("Carla Mendes", "carla@email.com");

        avaliacao(ana, "Interestelar", 5, "Melhor filme de espaço que já vi.");
        avaliacao(ana, "Matrix", 5, "Clássico da ficção científica.");
        avaliacao(ana, "Gravidade", 4, "Muito tenso, visual incrível.");
        avaliacao(ana, "The Office", 2, "Não é o meu tipo de humor.");
        avaliacao(bruno, "O Poderoso Chefão", 5, "Obra-prima.");
        avaliacao(bruno, "Breaking Bad", 5, "A melhor série que já assisti.");
        avaliacao(bruno, "Parasita", 4, "Roteiro surpreendente.");
        avaliacao(bruno, "Toy Story", 3, null);
        avaliacao(carla, "Toy Story", 5, "Assisto sempre com a família.");
        avaliacao(carla, "Divertida Mente", 5, "Emocionante.");
        avaliacao(carla, "O Senhor dos Anéis: A Sociedade do Anel", 4, "Mundo fantástico.");
    }

    private void titulo(String nome, TipoTitulo tipo, int ano, String direcao, String sinopse, String... nomesGeneros) {
        Titulo titulo = new Titulo();
        titulo.setNome(nome);
        titulo.setTipo(tipo);
        titulo.setAnoLancamento(ano);
        titulo.setDirecao(direcao);
        titulo.setSinopse(sinopse);
        titulo.setPosterUrl(imagem("capas", nome));
        titulo.setFundoUrl(imagem("fundos", nome));
        for (String g : nomesGeneros) {
            titulo.getGeneros().add(generos.get(g));
        }
        titulos.put(nome, tituloRepository.save(titulo));
    }

    private Usuario usuario(String nome, String email) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        return usuarioRepository.save(usuario);
    }

    private void avaliacao(Usuario usuario, String titulo, int nota, String comentario) {
        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setUsuario(usuario);
        avaliacao.setTitulo(titulos.get(titulo));
        avaliacao.setNota(nota);
        avaliacao.setComentario(comentario);
        avaliacao.setData(LocalDate.now());
        avaliacaoRepository.save(avaliacao);
    }

    private String imagem(String pasta, String nomeTitulo) {
        String arquivo = Normalizer.normalize(nomeTitulo, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
        for (String extensao : new String[]{".jpg", ".jpeg", ".png", ".webp"}) {
            String caminho = "img/" + pasta + "/" + arquivo + extensao;
            if (new ClassPathResource("static/" + caminho).exists()) {
                return "/" + caminho;
            }
        }
        return null;
    }
}
