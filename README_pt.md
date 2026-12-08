<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="Logotipo ALTGRAPH" width="150" />
</p>
# ALTGRAPH (v3.0 EVOLUTION)
<p>Ler em: <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README.md"> English</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_es.md"> Español</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_fr.md"> Français</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_it.md"> Italiano</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_de.md"> Deutsch</a> | <a href="https://github.com/DAVOE75/ALTGRAPH/blob/main/README_pt.md"> Português</a></p>

**ALTGRAPH** é uma extensão profissional de altimetria e desempenho de ciclismo de última geração para os ciclocomputadores **Hammerhead Karoo** (Karoo 2 e Karoo 3), desenvolvida por **hesiOX** utilizando o SDK oficial `karoo-ext`.
Revoluciona o conceito tradicional de altimetria de ciclismo incorporando um **Conjunto de 7 Modelos de Visualização Altimétrica 3D**, telemetria biomecânica, análise metabólica e avisos por voz em tempo real.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/logo-1.png" alt="Logotipo ALTGRAPH" width="350" />
</p>

## VERSÃO 3.0.55: MODO SUBIDA, NOVAS FONTES E ESTRATEGA MELHORADO

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055.png" alt="Climb mode" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/climb_mode_3055_b.png" alt="Climb mode on a steeper block" width="270" />
</p>

- **Modo subida** (Estratega e Clinômetro): ao começar uma subida as cores seguem a inclinação do bloco ativo, com flash e sinal sonoro de entrada, nome e categoria, barra de progresso e aviso «CUME» com o seu tempo. Sombra de texto opcional. O nome vem das subidas da rota, tal como o perfil da subida.
- **Estratega**: escolha as duas cifras grandes (distância, tempo até ao próximo cume, tempo até à meta, desnível, VAM, inclinação, hora de chegada, altitude, distância ao cume).
- **Clinômetro**: escala em duas partes (extremo superior comprimido), painel reorganizado em cartões, paleta Wahoo de 11 faixas, placa prateada ALTGRAPH© e a agulha longa escondida atrás do arco interior.
- **Fontes**: nova fonte de dados (Saira, Saira Narrow, Oswald, SIL OFL) para os números de todas as vistas, independente da fonte de texto.
- **Mapa**: a rota e a linha do Horizonte no mapa usam agora o esquema de cores escolhido.
- **Horizonte**: distância de previsão de 500 m e mais melhorias no seguimento da estrada.

## VERSÃO 3.0.54: SEGUNDO ARCO DO CLINÔMETRO, ARCOS LATERAIS, ZONAS E BRILHO

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_3054.png" alt="Clinometer with side arcs" width="270" />
</p>

- **O arco duplo agora é configurável**: o arco interior pode mostrar inclinação média, velocidade, potência, frequência cardíaca ou cadência, com duas agulhas opcionais.
- **Zonas**: frequência cardíaca em 5 zonas segundo a sua FC máx. e potência em 7 zonas segundo o seu FTP, com a zona indicada como "Z3". O arco de velocidade usa cores de conta-rotações (mph com unidades imperiais).
- **Arcos laterais** no anel aberto, no círculo quase fechado e no anel bússola: escolha um dado para cada lado, com escala, cores de zona e ponteiro deslizante próprios.
- **Brilho**: um brilho interior suave da cor de cada zona nos 15 designs, com controlos deslizantes de intensidade e raio e opção de cor única.
- Interruptores para mostrar ou ocultar a escala do relógio principal e a dos arcos secundários. Agulha branca com contorno fino da cor da inclinação, e o número grande fica centrado nos seus dígitos.
- **Horizonte (passeio livre)**: os blocos do Estratega usam as mesmas inclinações do 3D e ficam ancorados enquanto pedala, o traçado deixa de ficar numa reta ou na rua anterior, os nomes das ruas mudam mais depressa e o clinômetro usa a inclinação do Horizonte quando o Karoo marca 0 %.
- Uma rota desativada já não fica no mapa, e o Estratega usa o tipo de letra escolhido em Estilo.

## VERSÃO 3.0.53: CLINÓMETRO, ESTRATEGISTA RENOVADO E TERRENO DE 5 m MAIS INTELIGENTE

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053.png" alt="Estrategista de altimetria e Clinómetro" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_b.png" alt="Estrategista de altimetria com o Clinómetro de arco duplo" width="270" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_strategist_3053_c.png" alt="Estrategista de altimetria com o Clinómetro termómetro" width="270" />
</p>

### Clinómetro (novo campo ELITE)

Um relógio para a inclinação atual, como um velocímetro de carro mas de pendente. Adicione o campo **Clinómetro** a um perfil de rota e configure-o em **ELITE > Clinómetro**:

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/clinometer_styles.png" alt="Os 15 designs do Clinómetro" width="640" />
</p>

- **15 designs**, cada um com a sua miniatura no seletor: arco, semicírculo, anel aberto, blocos, arco fino, sem ponteiro, círculo quase fechado, arco duplo (média + atual), anel bússola, termómetro vertical, perfil ao vivo, zonas de esforço, arco com seta de tendência, barra horizontal e nível de bolha.
- **Escala**: completa (-20 % a +20 %), só subidas (0 % a 30 %), mista (-10 % a +25 %) ou a sua com De/Até. As cores distribuem-se em proporção ao intervalo, com vermelho intenso de 17 % a 25 % e preto acima.
- **Marcas** de 1 em 1, de 5 em 5 e de 10 em 10. Os números podem ser todos ou só mínimo, 0 e máximo.
- **Três campos configuráveis** em baixo: inclinação atual, média e máxima, altitude, subida e descida acumuladas, distância, velocidade, velocidade média, potência, pulsações e cadência, cada um com o seu ícone.
- As cores seguem o seu esquema de cores, a fonte segue o separador Estilo e o "%" é pequeno e elevado, como no gráfico 3D.
- Design **Zonas de esforço / inclinações máx. e mín.**: sob o valor pode mostrar a zona de esforço atual (nome e intervalo), a inclinação mais baixa e mais alta da rota até agora, ambas, ou nada.
- Se o Karoo não der inclinação (por exemplo um simulador com altitude fixa), o relógio usa a inclinação da rota carregada.

### Estrategista de altimetria, renovado

- Novo design limpo: distância restante e tempo até ao topo em números grandes, e os próximos blocos.
- Agora segue o **painel 2D**: tamanho do bloco, número de blocos ou a nova opção de **distância total ("Próximos X m / km")**. Funciona com rota, com o Horizonte Tático e em marcha livre.
- **Onde está**: o seu bloco tem uma borda branca fina e é sombreado à medida que avança. Com a baliza móvel, os blocos concluídos escurecem e, ao chegar ao último, carrega-se o grupo seguinte.
- O **tema do radar** (Oasis, Crisol, Névoa, Campo de força) aplica-se aos blocos. Os números são brancos com contorno fino e sombra, sempre com uma casa decimal e um "%" pequeno e elevado.
- O aviso de ataque é agora uma faixa compacta que já não tapa os dados.

### Terreno de 5 m mais inteligente com rota carregada

Onde um pacote provincial de 5 m cobre a rota, o perfil da rota é refinado com ele, mantendo a altitude da própria rota em pontes e túneis. Na rota de teste a subida passou de 802 m para 819 m.

### Horizonte Tático

- Nova opção **Preferir vias principais**: num cruzamento a saída é escolhida pela categoria da via (principal, secundária, local, caminhos).
- O tamanho do sub-bloco oferece agora **Auto** (por defeito) e **20 m**.
- O marcador de cruzamento mostra rotunda (○), cruzamento (+) ou dúvida (?).

### Outras melhorias

- Etiquetas de inclinação maiores no visor de subida, aproveitando o espaço entre vizinhas.
- Cores de baliza naturais, e o ciclista do radar assume a cor da baliza.

## VERSÃO 3.0.50: CORES DE INCLINAÇÃO, DEFINIÇÕES AGRUPADAS E MELHORIAS DO HORIZONTE (3.0.30 – 3.0.50)

### Esquemas de cores de inclinação

Novo seletor em **Estilo > Estilos de perfil e cores > Esquema de cores de inclinação**, com 11 paletas. Cada opção mostra a sua faixa de cores na lista pendente. Aplica-se ao perfil 3D, à barra de rota, ao mapa, ao cabeçalho e ao visualizador de subidas. A escala clássica do AltGraph continua por predefinição.

Cada faixa vai da esquerda para a direita, de uma descida íngreme a um muro (mais de 17 %). Os pequenos números por cima indicam a inclinação (%) de cada cor:

| Esquema | Cores | Estilo |
|---|---|---|
| **AltGraph** (predefinido) | <img src="art/schemes/altgraph.svg?v=2" width="330" alt="AltGraph" /> | A escala clássica |
| **Wahoo** | <img src="art/schemes/wahoo.svg?v=2" width="240" alt="Wahoo" /> | Inspirada na Wahoo: cinzentos, verdes, amarelo, laranja e bordeaux |
| **Viridis** | <img src="art/schemes/viridis.svg?v=2" width="270" alt="Viridis" /> | Adequada a daltónicos |
| **Magma** | <img src="art/schemes/magma.svg?v=2" width="270" alt="Magma" /> | Efeito lava |
| **Turbo** | <img src="art/schemes/turbo.svg?v=2" width="270" alt="Turbo" /> | Arco-íris vivo |
| **Cividis** | <img src="art/schemes/cividis.svg?v=2" width="270" alt="Cividis" /> | Adequada a daltónicos |
| **Alpenglow** | <img src="art/schemes/alpenglow.svg?v=2" width="270" alt="Alpenglow" /> | Pôr do sol alpino |
| **Oceano ao fogo** | <img src="art/schemes/ocean-fire.svg?v=2" width="270" alt="Oceano ao fogo" /> | Descidas frias, subidas quentes |
| **Terreno** | <img src="art/schemes/terrain.svg?v=2" width="270" alt="Terreno" /> | Aspeto de mapa físico |
| **Néon** | <img src="art/schemes/neon.svg?v=2" width="270" alt="Néon" /> | Visual de ciclocomputador moderno |
| **Âmbar monocromático** | <img src="art/schemes/amber.svg?v=2" width="270" alt="Âmbar monocromático" /> | Sóbrio e elegante |

### Definições mais claras

* Cada separador (Estilo, 3D, 2D, VAM, Pro e Elite) está organizado em **grupos recolhíveis**: cartões coloridos com ícone, resumo das opções e seta. Disponível nos seis idiomas.
* O fundo branco dos gráficos está agora em *Estilos de perfil e cores*.

### Cabeçalho 3D e dados Karoo

* Mais oito dados Karoo para o cabeçalho 3D: desnível, inclinação, potência normalizada, altitude, velocidade, distância, W/kg e potência média. Sem rota estão também disponíveis potência, frequência cardíaca e cadência. Sem dado mostra-se «--».
* Corrigido: a velocidade média ficava a 0. Agora usa uma média própria em movimento quando o Karoo não a fornece.
* Opção para arredondar as inclinações do gráfico 3D para números inteiros (desativada por predefinição, uma casa decimal).
* Cabeçalho: a unidade já não sobrepõe o título, separadores finos entre colunas, sem etiquetas de distância negativas, números grandes sem sobreposição com os tipos de letra XL/XXL e novo tamanho XXL.

### Gráficos

* Eixo vertical automático com predefinições, margem inferior de 5 %, animação mais rápida e seletor de exagero vertical (de x5 a x40).
* Linhas separadoras de blocos opcionais, opção para ocultar as linhas de cota (o texto mantém-se), perfil 2D plano opcional e botões de zoom configuráveis por gráfico.
* Visualizador de subidas: as etiquetas de distância do eixo X já não se sobrepõem e o tracejado do muro de desenvolvimento está mais limpo.
* Perfil TV 2D: os textos ajustam-se ao espaço sem sair nem sobrepor-se, desaparece o título «Lista de subidas» e os nomes dos cumes são colocados sempre que há espaço.

### Horizonte Tático (sem rota)

* Correções: depois de inversões de 180° na mesma estrada, rotundas tratadas como de sentido único, estrada prevista cortada em segmentos muito curtos (o 0 % à frente em retas) e vista presa nos 500 m.
* A distância preditiva fica separada do zoom, com opção de igualar o zoom ao radar. É a vista predefinida e um toque no gráfico passa a distâncias mais curtas e recomeça. Opções de 1 a 10 km, mais 15 e 20 km.
* Alertas sem rota, botões de deslocação, baliza a 20 %, nome da rua de reserva e linha prevista no mapa com toda a distância preditiva.
* Ao terminar uma rota carregada, ou ao sair dela num desvio, a vista volta ao Horizonte Tático até retomar a rota.

### Rotas

* **Rota percorrida em sentido contrário** (opção do Karoo): distâncias, desnível e subidas são agora reiniciados corretamente.
* Distância da saída obtida do Karoo e progresso reiniciado em rotas circulares.
* Sem deslocação contínua com a baliza fixa e melhor reconhecimento das saídas de rotunda e da continuação pela via principal.

### Terreno de 5 m

<p align="center">
 <img src="art/terrain_5m_vs_30m.png?v=1" alt="A mesma estrada de 3 km amostrada numa malha de 30 m e de 5 m" width="900" />
</p>

**A mesma estrada com duas resoluções de malha.** Um corte de 3 km do modelo MDT05: a malha de 30 m (a resolução habitual por predefinição) transforma a estrada em grandes degraus e suaviza as pequenas subidas e descidas, enquanto a de 5 m segue o terreno real. No detalhe de 600 m a malha de 30 m afasta-se até 1,7 m do terreno de 5 m e, em média em todo o corte, 0,4 m (a de 5 m é a referência, pelo que isto mede o detalhe perdido aos 30 m, não a precisão absoluta). A malha de 30 m da figura é calculada com os mesmos dados do MDT05, pelo que só muda a resolução.

* O índice de províncias está incluído e visível offline; já inclui Granada, Guadalajara, Huelva e Huesca.

---

## VERSÃO 3.0.29: HORIZONTE TÁTICO, MAPA SEM ROTA E TERRENO DE 5 m EM TODA A ESPANHA

* **Cabeçalho 3D sem rota**: pode agora escolher velocidade atual e velocidade média, além de desnível, distância, altitude e inclinações. As opções estão em **PRO > Cabeçalho 3D sem rota**.
* **Road Horizon melhorado**: reconhecimento mais fiável da rua sob o ciclista em cruzamentos, ruas ligadas e zonas com poucos dados, com manutenção da rua atual e melhor recuperação fora do mapa.
* **Linha prevista no mapa**: sem rota carregada, mostra a estrada prevista colorida pela inclinação. Pode ser ativada ou desativada e usar degradê suave em **PRO**.
* **Rotas carregadas**: continuam a funcionar como navegação, com o traçado, as subidas e a sobreposição no mapa.
* **Terreno de 5 m**: disponível para 22 províncias: A Coruña, Albacete, Alicante, Almería, Astúrias, Badajoz, Barcelona, Biscaia, Burgos, Cantábria, Castellón, Ceuta, Ciudad Real, Cuenca, Cáceres, Cádis, Córdova, Madrid, Múrcia, Valência, Álava e Ávila.

---

## VERSÃO 3.0.27: HORIZONTE TÁTICO (ROAD HORIZON) E TERRENO DE 5 m PARA ESPANHA
As últimas versões acrescentam a previsão da estrada à frente quando não há rota carregada, um terreno mais preciso e as ferramentas para o gerir.

### Horizonte Tático (Road Horizon): previsão sem rota

* Mostra o perfil de elevação da estrada à sua frente quando não há rota carregada, na vista 3D e no radar altimétrico. Segue a estrada por onde vai com os mapas offline do próprio Karoo e um modelo de terreno, e desenha os quilómetros seguintes com as cores de inclinação habituais.
* Usa os mesmos modos de baliza das rotas: baliza fixa a 20 % da janela (20 % atrás de si, 80 % à frente) ou baliza móvel com saltos de página. A grelha de blocos fica ancorada à estrada, por isso as percentagens e as cores não mudam enquanto avança.
* Cruzamentos: quando o caminho não é claro, o perfil continua a desenhar. Escolha a regra que segue: esquerda, em frente, direita; a rua com o mesmo nome; ou a menor curva. Um « ? » opcional marca onde começa a suposição, e se sair do caminho, recalcula sozinho.
* Reconhece a estrada em que está a partir do seu percurso recente, seja qual for o sentido em que está desenhada nos dados do mapa, e prefere a mais próxima. Preferência opcional por ciclovias. As pontes e os túneis são desenhados planos e as rotundas saem pela saída que segue a sua direção.
* Mensagens claras em vez de um perfil plano enganador: sem mapa offline, sem estrada detetada ou sem dados de terreno.
* Calibra as altitudes com o barómetro, mostra um nível de «confiança do terreno» e pode aprender pequenas correções das suas próprias saídas.
* Opções no **separador PRO** (cartão do Horizonte Tático): zoom do horizonte (de 500 em 500 m até 30 km), tamanho dos sub-blocos (50, 100, 250 ou 500 m), suavização do terreno, direção quando parado, onde mostrar (radar, 3D ou ambos), aviso de subida forte, inclinação máxima e um botão para repor. Cada opção tem uma breve descrição e respeita as unidades métricas ou imperiais.
* Só se aplica às saídas livres: com uma rota carregada, tudo funciona como antes.

### Terreno de 5 m por províncias (Espanha)

* Terreno opcional com resolução de 5 m, proveniente do **MDT05** do Instituto Geográfico Nacional (CNIG), instalado província a província a partir do separador PRO. O seletor aparece quando o mapa de Espanha (`spain.map`) está nos mapas offline do Karoo.
* Disponíveis agora: Alicante, Almería, Murcia e Valencia. Vão sendo acrescentadas mais províncias. Pode apagar uma província a qualquer momento para libertar espaço, e onde não houver nenhuma instalada usa-se o terreno de 30 m.
* Em testes com cerca de 58 km de saídas gravadas em redor de Alicante, o erro típico do desnível previsto nos 500 m seguintes desceu de cerca de 2,3 m para menos de 1 m. Os resultados podem variar noutras zonas.
* Dados de terreno: Obra derivada de MDT05 CC-BY 4.0 scne.es (Instituto Geográfico Nacional).

### Gestão do terreno

* O terreno de 30 m é descarregado por Wi-Fi (e, se permitir, com dados móveis) para a zona à sua volta, com um raio de 10 a 210 km. O botão «Descarregar terreno agora» fica verde quando está tudo.
* Apague o terreno descarregado com um só botão, ou deixe o AltGraph apagar o que já não usa ao fim de 30, 60, 90 ou 180 dias.
* O terreno é guardado na pasta própria do AltGraph, por isso não precisa de permissão de armazenamento.

### Zoom e controlos

* Aumentar e diminuir estão disponíveis como ações extra do Karoo, para comandos que as possam ativar (o Karoo reserva os seus próprios botões para mudar de página).
* O radar altimétrico segue sempre o zoom do mapa, e o 3D Global pode seguir opcionalmente o zoom do radar.
* Zoom por velocidade opcional para rotas carregadas: de 250 m a baixa velocidade até 5 km a alta velocidade.

### Teste com uma saída gravada

* Um botão do separador PRO reproduz um ficheiro GPX e indica quanto da estrada e das altitudes previstas coincide com a saída real.

---

## VERSÃO 3.0: EVOLUÇÃO

A 3.0 torna o AltGraph mais fácil de configurar, mais claro ao sol e mais útil na estrada.

* **Modelos de definições** (separador Estilo): Montanha, Plano e gravel, Competição e Limpo aplicam de uma só vez um conjunto de definições visuais. O modelo escolhido fica marcado enquanto não mexeres em nada. Nunca tocam no teu FTP, peso, licença, avisos de voz nem transmissão. Inclui «Repor definições visuais».
* **Fundo branco e estilo Cartaz**: gráficos com fundo branco e um estilo Cartaz (corpo preto, linhas de bloco douradas, barra de escala lateral); botões de zoom e textos do visor de subidas adaptados ao modo claro.
* **Escala vertical ajustada ao troço visível** (opcional): o perfil adapta-se às altitudes que vês (mediana de 3 pontos, folga superior, regra do nível do mar, histerese) e mostra o exagero vertical (p. ex. `14x`).
* **Filtro de pontos de interesse**: um interruptor principal abre a lista de tipos da Hammerhead (posto de apoio, caixa automático, bar, café, miradouro, água, adega…). Filtra-se pelo tipo real do ponto, não pelo nome.
* **Próximo reabastecimento** (opcional): distância ao próximo ponto de água, apoio, comida, café, loja, posto de combustível ou bar da tua rota.
* **Hora estimada de chegada e ritmo de desnível** (opcionais): chegada calculada com a tua velocidade média em movimento e desnível por hora.
* **Visor de subidas**: nota de dificuldade opcional (tipo índice Fiets) e resumo por voz ao coroar, com o teu tempo, a inclinação média e a VAM.
* **Radar altimétrico**: respeita os cantos arredondados do Karoo, a faixa esquerda é preenchida com a rota já percorrida, o troço percorrido é sombreado com as suas percentagens, o % vê-se mesmo que o troço seja mais longo que o ecrã e a inclinação máxima é colocada onde acontece.
* **Cabeçalho 3D mais flexível**: o nome da rota e as inclinações (atual, média e máxima) são interruptores separados; barra de escala opcional, texto de inclinação a preto sobre amarelo e laranja (opcional) e curvas em ferradura legíveis sobre fundo branco.
* **Detalhes**: botões de zoom e de passagem de página mais pequenos, arredondados e alinhados; sem etiquetas «OASIS»; separação de blocos contínua.
* **Desnível acumulado mais fiável**: o desnível usado pelos marcos e pelo resumo por voz filtra o ruído e a deriva lenta do barómetro (só conta uma subida quando ultrapassa 2 m).
* **Unidades métricas ou imperiais** (separador Estilo): os textos dos gráficos, do radar, do visor de subidas, do perfil TV 2D e do painel passam a pés e milhas. Os avisos de voz também seguem as unidades escolhidas.
* **Legenda da escala de blocos opcional**: o texto «Cada bloco = X / Cada sub-bloco = Y» sob o gráfico 3D pode ser ocultado e o perfil ganha esse espaço (o modelo Limpo oculta-o).

---

## VERSÃO 2.8: BALIZA PERSONALIZÁVEL, TRANSMISSÃO E MARCHA RECOMENDADA

* **Baliza do ciclista no 3D global**: posicionamento exato por distância (sem desfasamento) e opções de tamanho, forma (círculo, losango, seta) e cor no painel.
* **Marcha recomendada**: calculada pela inclinação na sua posição exata e pela sua **transmissão** (pratos e carretos configuráveis no separador 3D). O visualizador de subidas mostra «Rec. ⚙ XxY» pela inclinação média.
* **Novo ícone de ciclista KGhost**: branco com contorno preto interior para o rival virtual, preenchimento vermelho com contorno vermelho intenso para o ciclista; seta mais fina e curta.
* **Novos valores predefinidos**: rotação TV 2D e destaque de subidas ativos; barra de potência, barra em perspetiva isométrica, barra de energia e segmentos Strava desativados.
* Etiqueta «Barra de Zona de Treino» traduzida nos 6 idiomas.
* **Comportamento da baliza em 3D**: escolha entre baliza fixa (a 20%, o gráfico desloca-se; predefinição) ou baliza móvel com salto de página. Os blocos ficam ancorados à rota, pelo que as percentagens e cores já não mudam ao avançar.
* **Distância da rota**: total e restante no gráfico 3D. Se ocultar a marcha recomendada, o perfil desce e ganha altura.
* **Perfil mais limpo (opcional)**: une blocos vizinhos da mesma cor (Não / Auto conforme o zoom / Sempre) e oculta percentagens dentro de um intervalo (ex. de -2 a 2).
* **Etiqueta de inclinação «Limpa» (opcional)**: número branco alto sem caixa, com contorno exterior fino e sombra, e um pequeno % como símbolo de graus. Usa o seu tipo de letra e aplica-se ao 3D global e ao visualizador de subidas.
* **Melhorias 3D**: as etiquetas de inclinação ficam sobre o sombreado do troço percorrido, a etiqueta cresce com o zoom, a régua mostra as distâncias dos sub-blocos com zoom alto e as curvas em ferradura têm uma pequena linha vertical no gráfico.
* **Mapa**: a sobreposição de inclinação e a sua suavização são redesenhadas ao mudar a definição.
* **Versão 2.9.2**: a marcha recomendada usa a inclinação real logo à frente do ciclista (sem desfasamento com os blocos); sem cabeçalho, o indicador da marcha passa para baixo do zoom e o gráfico desce e cresce; «Rota/Faltam» é maior, abaixo da linha de altitude e com o seu tipo de letra; as percentagens dos blocos já percorridos são atenuadas; nova opção para unir blocos vizinhos dentro de uma margem de inclinação (0 = desativado, o bloco usa a média e a sua cor).
* **Versão 2.9.3**: marcha recomendada por esforço (cadência alvo: subidas 70-85, plano 85-95, descidas 90-100 rpm; velocidade estimada com FTP, peso e FC); desnível total e restante junto a «Rota/Faltam», com opção esquerda ou direita; a percentagem de cada bloco cabe sempre dentro do perfil; indicador da marcha sob o zoom também na horizontal, com o gráfico mais abaixo.
* **Versão 2.9.4**: corrigidos os botões de zoom e de passagem de página no gráfico global 3D (os de passagem tapavam o zoom); botões de passagem mais pequenos e do mesmo tamanho que o círculo visível; redesenho imediato a cada toque.
* **Versão 2.9.5**: o desnível junto a «Rota/Faltam» passa a ser opcional (desativado por predefinição) e os dados sobem para a linha dos botões de zoom; a régua mostra mais casas decimais (9,95 km); as estradas percorridas duas vezes são desdobradas no mapa (ida e volta, cada uma de um lado).
* **Versão 2.9.6**: os botões de zoom sobem para cima sempre que «Mostrar dados no cabeçalho» está desativado, mesmo que «Mostrar inclinação máxima» continue ativa.
* **Versão 2.9.7**: aviso de subida (um banner durante o percurso 400 m antes de cada subida com nome, comprimento, inclinação e categoria), painel em modo escuro e claro com interruptor sol/lua, um único FTP partilhado por toda a app e definições mais bem organizadas. A opção inacabada do virtual pacer foi removida.
* **Versões 2.9.8 a 2.9.10**: melhorias de legibilidade ao sol no **Perfil TV 2D**: linha restante em branco de alto contraste, linha vertical do ciclista ajustada à altura do perfil, desnível percorrido e restante, posição inteligente das etiquetas de km/desnível restantes e lista de subidas com marca ✓ de concluída.
* **Versão 2.9.11**: a lista de subidas desce no modo vertical para não ficar colada ao título.
* **Versões 2.9.13 a 2.9.16** (correções): nas rotas de ida e volta pela mesma estrada escolhe-se o troço que coincide com o sentido da marcha (já não salta para o troço de volta enquanto ainda subes, nem o perfil corre ao contrário); ao carregar outra rota já não ficam subidas nem linhas do mapa da rota anterior; no Perfil TV 2D vertical, as etiquetas horizontais de km e desnível ajustam-se em ambos os extremos e o minimapa usa toda a largura quando não há subidas.
* **Versão 2.9.17**: nova opção de **fundo branco** nos gráficos; etiquetas horizontais de km e desnível no Perfil TV 2D vertical; ajustes de layout do painel em todos os idiomas; o tipo e o tamanho de letra escolhidos aplicam-se a todo o perfil 3D; sombreado direcional do relevo.
* **Versão 2.9.18**: nova opção de **escala vertical ajustada ao troço visível** (perfil 3D, desativada por defeito): a forma do terreno vê-se com zooms curtos. É opcional porque, em alguns zooms, uma inclinação de 1,5 % pode parecer um alto de montanha.
* **Versão 2.9.19**: novo estilo **Cartaz** para o fundo branco (corpo preto, linhas de bloco douradas e números de inclinação brancos); botões de zoom e textos do visor de subidas adaptados ao modo claro; o troço percorrido escurece no modo Clássico e clareia no Cartaz; no cabeçalho 3D, o nome da rota e as inclinações (atual, média e máxima) são interruptores separados; no perfil 2D, os valores restantes já não levam sinal negativo.
* **Versão 2.9.20**: acabamentos do estilo Cartaz: linhas de separação de blocos contínuas em todos os modos; botões de zoom mais pequenos, arredondados e translúcidos com os símbolos centrados; botões de passagem de página à altura do zoom; o nome da rota ajusta a posição do zoom, da engrenagem e dos botões de passagem.
* **Versão 2.9.21**: barra de escala lateral no estilo Cartaz; setas de vento mais afastadas da fita; a cota de cume substitui a do bloco quando coincidem; etiquetas de inclinação do fundo branco clássico com preenchimento branco, contorno preto e sombra escura.
* **Versão 2.9.22**: refinamentos do eixo ajustado: o cume fica sempre dentro do gráfico, regra do nível do mar, histerese de 20 %, constantes ajustáveis e etiqueta de **exagero vertical** (p. ex. `14x`); preenchimento plano dos blocos (sem neblina) no fundo branco clássico; sem etiquetas «OASIS» no perfil de subidas.
* **Versão 2.9.23**: o eixo ajustado usa um filtro de mediana e deixa ar por cima (os dados ocupam 70 % da altura, fator vertical 15, mínimo 30 m); **texto de inclinação a preto sobre amarelo e laranja** (opcional); **barra de escala lateral** opcional, para o gráfico de rota 3D e para o perfil de subidas (ativada por defeito); as curvas em ferradura veem-se a preto com contorno branco sobre fundo branco; **filtro de pontos de interesse** com um interruptor principal que abre a lista de tipos da Hammerhead (posto de apoio, caixa automático, bar, café, miradouro, água, adega…).

---

## VERSÃO 2.3: AVISOS POR VOZ DE SUPERFÍCIE (CASCALHO / TRILHA / ASFALTO) & SELETOR DE VOZ

Na versão 2.3, o AltGraph alarga as capacidades do **Copiloto de Voz** com a deteção do tipo de piso e personalização acústica avançada:

* **Avisos de Troços de Superfície (Cascalho / Trilha / Asfalto)**:
  * Deteção da transição de superfície através de waypoints/POIs no traçado (`gravel`, `grava`, `ripio`, `sterrato`, `kies`, `trail`, `sendero`, `mtb`, `singletrack`, `asfalto`, `asphalt`, `road`, `paved`).
  * Anúncio por voz antecipado ao entrar no setor indicando o tipo de superfície e a distância exata até à próxima transição. Exemplo: *"Entrando em trecho de cascalho, durante 2,4 quilómetros"* ou *"Entrando em trecho de trilha, durante 800 metros"*.
  * Interruptor independente nas definições **ELITE > Copiloto de Voz**.
* **Seletor de Voz Feminina / Masculina**:
  * Permite escolher nas definições entre timbre de voz feminino ou masculino para uma experiência à medida.
* **Sincronização e Rigor do Copiloto**:
  * Ajuste de cadência nos alertas de cume (500m e 100m) em tempo real sem latência.
  * Correção dos alertas de posição e ultrapassagem face ao ciclista virtual (Ghost).
  * Localização integral de todas as locuções nos 6 idiomas (Português, Espanhol, Inglês, Alemão, Francês, Italiano).

---

## VERSÃO 2.2: COPILOTO DE VOZ ALTIMÉTRICO PROFISSIONAL (ÁUDIO BLUETOOTH)

> [!NOTE]
> **Requisito de áudio no Karoo 2 e Karoo 3**: O altifalante/buzzer interno integrado nos dispositivos Hammerhead Karoo foi concebido a nível de hardware exclusivamente para sinais sonoros de sistema a volume fixo (beeps de radar e navegação). Para ouvir as locuções de voz humana sintetizada (Text-to-Speech) do Copiloto, é **indispensável emparelhar um dispositivo de áudio Bluetooth** (auriculares, auscultadores de condução óssea tipo Shokz ou uma mini coluna Bluetooth no guiador). Ao emparelhar o dispositivo Bluetooth, o sistema Karoo ativará de imediato o controlo de volume multimédia.

Na versão 2.2, o AltGraph introduz um sistema completo de **avisos por voz audíveis (Voice Copilot)** a correr em segundo plano via Bluetooth e configurável no menu **ELITE**:

* **Avisos de Subidas e Cumes**:
  * Anúncio por voz na aproximação ao início da subida com o nome do passo, quilómetros de ascensão, inclinação média e categoria oficial.
  * Progressão da subida: anúncio de cada quilómetro superado com leitura da inclinação atual.
  * Duplo aviso de cume: alerta prévio a 500 metros e aviso final a 100 metros de coroar.
* **Alerta de Agravamento de Inclinação (Slope Ahead)**:
  * Analisa o traçado seguinte e avisa com antecedência quando o troço ultrapassa o patamar de inclinação média configurado pelo ciclista (ajustável para 6%, 7%, 8%, 9%, 10% ou 12%). Exemplo: *"A subida agrava-se: próximos 500 metros a 10.4 por cento de média."*
* **Deteção de Descansos e Alívio de Inclinação**:
  * Notifica quando uma subida acentuada suaviza para permitir recuperação e ritmo constante.
* **Muros e Rampas Extremas**:
  * Aviso preventivo perante inclinações de 15% ou superiores para preparar a relação mecânica antecipadamente.
* **Curvas em Gancho (Apex Cues)**:
  * Avisos por voz na aproximação a ganchos apertados com forte desnível.
* **Marcos de Desnível Acumulado**:
  * Notificação por voz ao atingir marcos de ganho de elevação acumulado (a cada 250m ou 500m) acompanhada da altitude atual.
* **Resumo Periódico de Atividade**:
  * Locução periódica configurável (a cada 3, 5, 10, 15 ou 20 km) resumindo distância total, velocidade média e ganho de elevação acumulado.
* **Alerta de Cadência Baixa em Subida**:
  * Aviso preventivo quando a cadência cai abaixo de 60 rpm em inclinações superiores a 8%.
* **Alerta de Reserva Anaeróbica W'bal**:
  * Notificação prioritária quando a bateria anaeróbica fica abaixo dos 20% para evitar a exaustão.
* **Rádio-Corrida KGhost (Diferença e Ultrapassagem)**:
  * Leitura periódica da distância métrica e cronométrica face ao ciclista virtual (Ghost), configurável a cada 500m, 1 km, 2 km ou 5 km.
  * Avisos instantâneos quando assumes a liderança ou quando o Ghost te ultrapassa.
* **Pontos de Água (POIs)**:
  * Notificação sonora a menos de 150 metros de fontes e pontos de água registados no percurso.
* **Fidelidade Acústica e Gestão Inteligente de Áudio**:
  * Tom prévio de atenção (Pre-Chime): emite um sinal sonoro antes do início da fala para ativar atempadamente os auriculares Bluetooth e evitar que as primeiras sílabas sejam cortadas.
  * Ritmo de fala calibrado (0.95x) para máxima clareza com vento.
  * Motor TextToSpeech nativo com atenuação de música (audio ducking) e fila prioritária anti-sobreposição.

---

## VERSÃO 1.1.0 ELITE: PASSOS DE MONTANHA DEFINIDOS PELO UTILIZADOR (POIs)

A funcionalidade mais aguardada para cicloturismo e competição de topo: **definir com exatidão métrica quais as subidas que são verdadeiros passos de montanha, impedindo que algoritmos automáticos dividam a subida em duas devido a zonas planas ou falsos planos intermédios**.

### Como funciona?
1. **Deteção por POIs na rota (Komoot, Strava, RideWithGPS ou Karoo Dashboard)**:
 - Ponto de início: `INICIO: NomeSubida` ou `START: NomeSubida` (ex: `INICIO: Alto da Torre`).
 - Cume da subida: `CIMA: NomeSubida` ou `SUMMIT: NomeSubida` (ex: `CIMA: Alto da Torre`).
 - *Ou apenas Cume*: Se marcar apenas `CIMA: Serra da Estrela`, o AltGraph calcula de forma inteligente o início natural da subida no vale.
2. **Categorização Oficial e Forçada**:
 - **Automática segundo Vuelta / APM**: O AltGraph calcula distância, ganho de elevação, inclinação média e atribui a categoria oficial (4ª, 3ª, 2ª, 1ª ou Especial/HC).
 - **Categoria Forçada Manual**: Adicionando a categoria entre parênteses retos (ex: `CIMA: Torre [HC]`, `[1C]` ou `[2C]`), o sistema assume-a de imediato.
3. **Prevalência Total**:
 - As suas subidas personalizadas **substituem e anulam qualquer subida detetada automaticamente**, unindo os descansos e exibindo o nome real no **Visualizador de Subidas**, no **Perfil TV 2D** e na **Barra de Rota**.
4. **Persistência por Rota e Catálogo Global GPS (Estilo Dashboard)**:
 - **Ao nível da Rota**: A subida fica gravada para o itinerário ativo, sendo restaurada imediatamente em sessões futuras mesmo sem os POIs originais.
 - **Ao nível Global GPS**: Guardada com coordenadas GPS exatas de início e cume; qualquer outro percurso que passe pelas mesmas coordenadas reconhece e ativa a subida automaticamente!
5. **Ícones de Ciclistas Redesenhados**:
 - Novos ícones vetoriais aerodinâmicos de contrarrelógio / triatlo, aumentados para máxima legibilidade na barra de alertas.

## NOVA INTEGRAÇÃO: WIDGET KGHOST NO RADAR ALTIMÉTRICO (v1.0.85 ELITE)

Nas Funções Radar Elite, pode agora ativar o **Gap [KGhost](https://github.com/lockevod/KGhost)**, visualizando em tempo real na barra de alertas do Radar Altimétrico a disputa contra o ciclista virtual (Ghost):
- **Visualização Dupla Profissional**: Ciclista real em vermelho bordeaux e ciclista Ghost em cinzento claro metalizado com sombreamento subtil, ligados por uma seta dinâmica que aponta para o líder.
- **Posicionamento Tático em Tempo Real**: Se estiver na frente, o seu ciclista aparece na dianteira (à direita em horizontal, em cima em vertical). Se o Ghost liderar, ele assume a frente visual.
- **Métricas em Direto**: Diferença precisa em tempo e distância em tempo real (ex. `+4:46 / +3.7 km`).
- **Alternância Inteligente**: Ciclo fluido de 4 segundos entre o widget do Ghost e os avisos de montanha/paredes.
- **Agradecimento e Colaboração Especial**: Esta funcionalidade resulta da colaboração próxima entre a **AltGraph** e a aplicação [**KGhost**](https://github.com/lockevod/KGhost) desenvolvida para Hammerhead Karoo. Requer a instalação da app [**KGhost**](https://github.com/lockevod/KGhost), a cujos desenvolvedores agradecemos sinceramente pela cooperação para elevar o desempenho no ciclismo.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_settings.png" width="230" alt="Definição Gap KGhost no Radar Elite" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_kghost_radar.png" width="230" alt="Widget KGhost no Radar Altimétrico" />
</p>

## VERSÃO 1.0.78: PERFIL TV 2D (ELITE)

- **Perfil TV 2D (Novidade ELITE)**: Novo campo de dados visual que reproduz os perfis altimétricos das transmissões televisivas das Grandes Voltas (Tour de France, Giro d'Italia, La Vuelta). Desenha a silhueta da etapa e preenche dinamicamente em tempo real a área percorrida com o seu tom néon favorito (**Amarelo Tour de France**, **Rosa Giro d'Italia**, **Vermelho La Vuelta**, Verde Clássicas, Ciano ou Branco Puro).
- **Detecção de Subidas e Lista Centrada**: Destaque das montanhas em cinzento claro contrastado no perfil e no minimapa de rota, com cabeçalho centrado e detalhe completo (categorias, distâncias e inclinações médias).
- **Rotação Horizontal a 90°**: Ajuste exclusivo no menu Elite para rodar o gráfico 90º e desfrutar da largura visual máxima no Karoo.

<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/rutapuritoTV.png" width="500" alt="Perfil TV Branco" />
</p>
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv.png" width="250" alt="Perfil TV Amarelo" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltv1.png" width="250" alt="Perfil TV Rosa" />
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/perfiltvve.png" width="250" alt="Perfil TV Vermelho" />
</p>

## VERSÃO 1.0.44: PACING DINÂMICO E TRANSIÇÕES SUAVES

- **Power Guide / Pacing (Novidade ELITE)**: Sistema inteligente de gestão de ritmo integrado no Radar Altimétrico. Com base no seu FTP, calcula os watts ideais em tempo real para cada secção da subida e mostra alertas estratégicos no ecrã (` ALVO: 240W` ou ` FORÇA: 300W`). O seu diretor desportivo no guiador!
- **Transições Suaves (Novidade ELITE)**: Opção para suavizar as transições visuais entre blocos de inclinação no Radar Altimétrico.

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_smooth_gradients_v2.png" width="400" alt="Transições Suaves" /></p>

## VERSÃO 1.0.43: TEXTURAS DE TERRENO (GRAVEL/BTT)

- **Texturização de Superfície (Novidade ELITE)**: Texturas visuais dinâmicas para Gravilha (Gravel) e Trilhos sobrepostas à inclinação 3D.

## ESTABILIDADE, RESOLUÇÃO E MOTOR DE RASTREIO (v1.0.10 - v1.0.40)

- **Resolução de Radar Personalizável**: Bloqueie a resolução em **20m, 50m, 100m, 150m, 300m, 500m ou 1km**.
- **Motor GPS Blindado**: Algoritmo reescrito para eliminar reinícios a 0 metros durante recálculos de rota.
- **Traduções Nativas**: 100% traduzido em português, inglês, espanhol, francês, italiano e alemão.

## VERSÃO 1.0.9: HISTOGRAMA DE ZONAS DE INCLINAÇÃO ELITE

- **Zonas de Inclinação (Histograma %)**: Analise a percentagem de tempo e distância percorrida em cada uma das 8 faixas de inclinação (desde descidas até inclinações extremas >17%).

<p align="center"><img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_gradient_zones.png" width="300" alt="Zonas de Inclinação" /></p>

## VERSÃO 1.0.5: ESCALA DINÂMICA E MAPA COLORIDO

| Rota Colorida | Detalhe de Rampas Duras | Vista de Subida Individual |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors.png" width="220" alt="Rota 1" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_2.png" width="220" alt="Rota 2" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_map_route_colors_3.png" width="220" alt="Subida" /> |

## VERSÃO 1.0.0: RADAR ALTIMÉTRICO E EXPERIÊNCIA PRO

### Radar Altimétrico (Sobreposição de Mapa 3D)
Sobrepõe o relevo do terreno diretamente no seu mapa de navegação Karoo.
<p align="center">
 <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_radar_altimetrico.png" width="400" alt="Radar Altimetrico" />
</p>

## Capturas de Ecrã Reais no Karoo 3

| Painel de Estilo | Menu de Seleção | Painel Completo |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_settings_estilo.png" width="220" alt="Estilo" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_data_selection.png" width="220" alt="Seleção" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_dashboard_completo.png" width="220" alt="Painel" /> |

| Altimetria 3D (200m) | Altimetria 3D (1km) | Altimetria 3D (10km) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile.png" width="220" alt="3D 200m" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_1km.png" width="220" alt="3D 1km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_10km.png" width="220" alt="3D 10km" /> |

| Altimetria 3D (20km) | Altimetria 3D (200km) | Visor de Subidas (3ª Cat) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_20km.png" width="220" alt="3D 20km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_200km.png" width="220" alt="3D 200km" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer.png" width="220" alt="Visor de Subidas 3ª Cat" /> |

| Visor de Subidas (HC) | Visor de Subidas (Isométrico) | GPS Isométrico (Global) |
| :---: | :---: | :---: |
| <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_especial.png" width="220" alt="Visor HC" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_climb_viewer_iso.png" width="220" alt="Visor Iso" /> | <img src="https://raw.githubusercontent.com/DAVOE75/ALTGRAPH/main/art/screenshot_3d_profile_gps.png" width="220" alt="GPS Iso" /> |

---

## Conjunto de 6 Modelos Altimétricos Revolucionários
1. ** Clássico 3D**: Relevo chanfrado elegante, sombreado suave de 0 a 15% e etiquetas nítidas.
2. ** Horizonte Isométrico**: Visão cockpit em perspetiva com feixe de luz dinâmico inclinado à rampa.
3. ** Oásis e Muros Táticos**: Destaque para áreas planas de recuperação (` OASIS`) e avisos de rampas duras (` MURO`).
4. ** Campo de Força e Fadiga**: Linhas de tensão gravitacional e guia de ritmo VAM.
5. ** Monólito de Obsidiana**: Cristal escuro facetado com núcleo de plasma brilhante.
6. ** Mapa Isométrico Global**: Reconstrução isométrica real da estrada gerada pelas coordenadas GPS.

### Escala de Inclinação de Alta Visibilidade

| Inclinação | Cor | Tonalidade | Sensação / Terreno |
| :--- | :---: | :--- | :--- |
| **≤ -10.0%** | | Azul marinho escuro | Descida muito acentuada |
| **-10.0% a -5.0%** | | Azul escuro | Descida acentuada |
| **-5.0% a -2.0%** | | Azul médio | Descida suave |
| **-2.0% a < 0.0%** | | Azul celeste | Falso plano a descer |
| **0.0% a 3.0%** | | Verde floresta intenso | Plano / Falso plano a subir |
| **3.0% a 5.0%** | | Amarelo forte | Subida moderada |
| **5.0% a 8.0%** | | Laranja intenso | Subida exigente |
| **8.0% a 10.0%** | | Laranja tijolo | Rampa dura |
| **10.0% a 13.0%** | | Vermelho intenso | Muro duro |
| **13.0% a 17.0%** | | Granate escuro | Muro extremo |
| **> 17.0%** | | Preto azeviche | Inclinação extrema (>17%) |

### Arquitetura Zero-Allocation para Karoo 3
* Motor de renderização sem alocação de memória: zero pausas do Garbage Collector (GC).
* Reutilização em tempo real de buffers Bitmap e Canvas.

---

## ALTGRAPH vs Climber Nativo do Karoo
ALTGRAPH não substitui o Climber nativo, mas complementa-o oferecendo uma **perspetiva gráfica total**:
- **Avanço Contínuo em Janela de 50m**: O perfil desliza suavemente com a cadência da pedalada.
- **6 Modelos Visuais**: Experiência personalizada adaptada ao seu estilo.
- **Zoom Tátil Instantâneo**: Alterne entre 200m, 1km, 10km, 20km e 50km com um simples toque no ecrã.
- **Grau de Fadiga (GF)**: Cálculo científico da dureza da subida baseado nos coeficientes APM.

---

## Instalação no Karoo 2 e Karoo 3
Baseado no SDK oficial `karoo-ext`, a instalação **não requer root** e é 100% segura.

**Via Sideloading (Recomendado para Karoo 3):**
1. Descarregue o ficheiro `app-release.apk` da versão mais recente nas [Releases do GitHub](https://github.com/DAVOE75/ALTGRAPH/releases).
2. Transfira-o para o Karoo através da aplicação oficial **Hammerhead Companion** no seu smartphone.
3. Uma vez instalada, o ALTGRAPH procura automaticamente futuras atualizações.

**Via ADB (Avançado):**
1. Ative as Opções de Programador e a depuração USB no Karoo.
2. Ligue o dispositivo ao computador e execute: `adb install -r app-release.apk`

---

#### Tipos de letra

Saira e Oswald estão incluídas sob a [SIL Open Font License 1.1](app/src/main/assets/fonts/OFL-Saira-Oswald.txt) (Copyright 2020 The Saira Project Authors, Copyright 2016 The Oswald Project Authors). São usadas sem modificações, como ficheiros de letra incluídos; o texto da licença é distribuído com a app.

#### Licença

Copyright © 2026 David García Pascual. **Todos os direitos reservados.** O código e os recursos do ALTGRAPH são obra original do autor e são publicados apenas para consulta. Não é permitido copiá-los, modificá-los, redistribuí-los nem reutilizá-los noutros projetos sem autorização prévia por escrito. Veja [LICENSE](LICENSE). As funções ELITE são atualmente gratuitas e passarão a ser pagas por subscrição.

---

## Apoiar o projeto

Se aprecia o ALTGRAPH e deseja apoiar o seu desenvolvimento contínuo:

<div align="center">
 <a href="https://buymeacoffee.com/hesiox" target="_blank">
 <img src="https://img.shields.io/badge/_Pague--me_um_café-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black" alt="Pague-me um café" />
 </a>
</div>
