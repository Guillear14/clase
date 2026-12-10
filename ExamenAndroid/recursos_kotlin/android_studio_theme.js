// =========================================================================================
// TEMA NEGRO CON SOMBREADOS + COLORES OFICIALES DE ANDROID STUDIO (DARCULA)
// (recursos_kotlin/android_studio_theme.js)
// =========================================================================================

(function () {
    const style = document.createElement('style');
    style.textContent = `
        :root {
            --bg-main: #050507 !important;
            --bg-card: #0e1015 !important;
            --bg-code: #000000 !important;
            --border-subtle: rgba(255, 255, 255, 0.06) !important;
        }
        html, body {
            background-color: #050507 !important;
            color: #f8fafc !important;
        }
        .top-nav, .navbar {
            background-color: rgba(5, 5, 7, 0.94) !important;
            border-bottom: 1px solid rgba(255, 255, 255, 0.06) !important;
            box-shadow: 0 8px 24px rgba(0, 0, 0, 0.85) !important;
        }
        /* Tarjetas y contenedores diferenciados solo por sombreado suave */
        .card-block, .step-card, .variant-card, .builder-panel, .column-builder-card,
        .phone-card, .code-card, .phone-panel, .code-panel, .help-table-card, .cheatsheet-card,
        .presets-bar, .nav-btn, .ai-panel, .ai-home-box, .wizard-question-box, .piso-card {
            background: #0e1015 !important;
            border: 1px solid rgba(255, 255, 255, 0.05) !important;
            box-shadow: 0 12px 32px rgba(0, 0, 0, 0.85), 0 2px 8px rgba(0, 0, 0, 0.6) !important;
        }
        /* Bloques de código con fondo negro puro y solo sombreado */
        pre {
            background-color: #000000 !important;
            border: 1px solid rgba(255, 255, 255, 0.07) !important;
            border-radius: 10px !important;
            box-shadow: inset 0 2px 10px rgba(0, 0, 0, 0.9), 0 8px 22px rgba(0, 0, 0, 0.75) !important;
            color: #a9b7c6 !important;
        }
        pre code {
            background: transparent !important;
            color: #a9b7c6 !important;
            font-family: 'JetBrains Mono', 'Consolas', 'Fira Code', monospace !important;
        }

        /* COLORES OFICIALES DE ANDROID STUDIO (DARCULA) */
        /* Palabras reservadas (fun, val, var, class, open, data, when, if, else, return, package, import) */
        .as-kw, .kw {
            color: #CC7832 !important;
            font-weight: 700;
        }
        /* Anotaciones (@Composable, @Preview, @DrawableRes, @RequiresApi) */
        .as-an, .an {
            color: #BBB529 !important;
            font-weight: 600;
        }
        /* Textos entre comillas ("...") */
        .as-st, .st {
            color: #6A8759 !important;
        }
        /* Comentarios (// ... y /* ... */) */
        .as-cm, .cm {
            color: #808080 !important;
            font-style: italic;
        }
        /* Números (12.dp, 1f, 0, 100) */
        .as-num, .num {
            color: #6897BB !important;
        }
        /* Componentes Compose, Clases y Funciones (Column, Row, Text, Button, ViewModel...) */
        .as-tp, .tp, .as-fn, .fn {
            color: #FFC66D !important;
        }
        /* Propiedades y parámetros con nombre (modifier =, text =, value =, onClick =, _uiState) */
        .as-prop {
            color: #9876AA !important;
        }
        /* Botón automático de copiar en bloques <pre> de páginas 1..9 y 13..14 */
        .as-pre-wrap {
            position: relative;
        }
        .as-auto-copy {
            position: absolute;
            top: 8px;
            right: 8px;
            z-index: 5;
            background-color: #10b981;
            color: #052e16;
            border: none;
            border-radius: 6px;
            padding: 4px 10px;
            font-size: 0.74rem;
            font-weight: 900;
            cursor: pointer;
            opacity: 0.9;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.7);
        }
        .as-auto-copy:hover {
            opacity: 1;
            background-color: #34d399;
        }
    `;
    document.head.appendChild(style);

    const KOTLIN_REGEX = new RegExp(
        [
            '(\\/\\*[^*]*\\*+(?:[^/*][^*]*\\*+)*\\/|\\/\\/[^\\n]*)',
            '("(?:\\\\.|[^"\\\\])*")',
            '(@[A-Za-z_]\\w*)',
            '\\b(package|import|class|open|data|enum|object|interface|fun|val|var|by|private|protected|public|internal|override|return|if|else|when|for|while|do|in|is|as|true|false|null|init|lateinit|const|this|super)\\b',
            '\\b(0x[0-9A-Fa-f_]+|\\d+(?:\\.\\d+)?[fFL]?)\\b',
            '\\b([a-zA-Z_]\\w*)(?=\\s*=[^=])',
            '\\b([A-Z]\\w*)\\b',
            '(\\b_[a-zA-Z_]\\w*|\\b(?:uiState|state|vm|items|item|remember|mutableStateOf|collectAsState|viewModel|painterResource|stringResource|listOf|setOf|mutableSetOf|emptyList|emptySet|copy|update|filter|map|forEach|sumOf|count|random)\\b)'
        ].join('|'),
        'g'
    );

    function escaparHTML(str) {
        return str
            .replace(/&/g, '&amp;')
            .replace(/</g, '&lt;')
            .replace(/>/g, '&gt;');
    }

    window.colorearTextoKotlinAS = function (rawText) {
        let resultado = '';
        let ultimoIndice = 0;
        KOTLIN_REGEX.lastIndex = 0;
        let match;

        while ((match = KOTLIN_REGEX.exec(rawText)) !== null) {
            if (match.index > ultimoIndice) {
                resultado += escaparHTML(rawText.slice(ultimoIndice, match.index));
            }
            const textoMatch = escaparHTML(match[0]);
            if (match[1] !== undefined) {
                resultado += `<span class="as-cm">${textoMatch}</span>`;
            } else if (match[2] !== undefined) {
                resultado += `<span class="as-st">${textoMatch}</span>`;
            } else if (match[3] !== undefined) {
                resultado += `<span class="as-an">${textoMatch}</span>`;
            } else if (match[4] !== undefined) {
                resultado += `<span class="as-kw">${textoMatch}</span>`;
            } else if (match[5] !== undefined) {
                resultado += `<span class="as-num">${textoMatch}</span>`;
            } else if (match[6] !== undefined) {
                resultado += `<span class="as-prop">${textoMatch}</span>`;
            } else if (match[7] !== undefined) {
                resultado += `<span class="as-tp">${textoMatch}</span>`;
            } else if (match[8] !== undefined) {
                resultado += `<span class="as-prop">${textoMatch}</span>`;
            } else {
                resultado += textoMatch;
            }
            ultimoIndice = KOTLIN_REGEX.lastIndex;
        }

        if (ultimoIndice < rawText.length) {
            resultado += escaparHTML(rawText.slice(ultimoIndice));
        }
        return resultado;
    };

    function aplicarColoresACode(codeEl) {
        if (!codeEl) return;
        const raw = codeEl.textContent || '';
        if (!raw.trim()) return;
        if (codeEl.dataset.asColoredText === raw && codeEl.querySelector('span')) return;

        codeEl.innerHTML = window.colorearTextoKotlinAS(raw);
        codeEl.dataset.asColoredText = codeEl.textContent;
    }

    window.aplicarColoresAndroidStudio = function () {
        document.querySelectorAll('pre code').forEach(aplicarColoresACode);
    };

    const TODAS_LAS_PAGINAS = [
        { href: 'pagina1_estructura_mvvm.html', label: '1. MVVM' },
        { href: 'pagina2_columns_lazycolumns.html', label: '2. Columns/Lazy' },
        { href: 'pagina3_items_complejos.html', label: '3. Items 3+' },
        { href: 'pagina4_grids.html', label: '4. Grids' },
        { href: 'pagina5_restaurante_practica.html', label: '5. Restaurante' },
        { href: 'pagina6_colecciones_set.html', label: '6. Sets' },
        { href: 'pagina7_componentes_iconos_dropdown.html', label: '7. Componentes' },
        { href: 'pagina8_ejercicios_clase.html', label: '8. Ejercicios Hechos' },
        { href: 'pagina9_analizador_enunciados.html', label: '9. Analizador + 10 Prácticas' },
        { href: 'pagina10_constructor_ui.html', label: '🧱 10. Constructor' },
        { href: 'pagina11_combinaciones_pantallas_y_plantillas.html', label: '🧬 11. Plantillas + Combos' },
        { href: 'pagina12_guia_definitiva_paso_a_paso.html', label: '🧭 12. Paso a Paso' },
        { href: 'pagina13_razonamiento_conceptos_clave.html', label: '🧠 13. Conceptos 7 Puntos' },
        { href: 'pagina14_practicas_guiadas.html', label: '📝 14. Prácticas Guiadas' }
    ];

    function sincronizarBarraNavegacion() {
        const navContainer = document.querySelector('.page-links, .nav-links');
        if (!navContainer) return;
        const archivoActual = decodeURIComponent((window.location.pathname.split('/').pop() || '')).toLowerCase();
        const usaPill = navContainer.classList.contains('nav-links');

        navContainer.innerHTML = TODAS_LAS_PAGINAS.map(p => {
            const esActiva = (archivoActual === p.href.toLowerCase());
            const cls = usaPill
                ? ('nav-pill' + (esActiva ? ' active' : ''))
                : (esActiva ? 'active' : '');
            return `<a href="${p.href}"${cls ? ` class="${cls}"` : ''}>${p.label}</a>`;
        }).join('');
    }

    function inyectarBotonesCopiarEnPre() {
        document.querySelectorAll('pre').forEach(pre => {
            if (pre.dataset.asHasCopyBtn) return;
            const codeEl = pre.querySelector('code');
            if (codeEl && codeEl.id === 'liveKotlinOutput') return;
            if (pre.closest('.code-box') && pre.closest('.code-box').querySelector('.btn-copy-as')) return;
            if (pre.previousElementSibling && pre.previousElementSibling.classList.contains('code-header')) return;
            if (pre.previousElementSibling && pre.previousElementSibling.querySelector && pre.previousElementSibling.querySelector('.copy-btn')) return;

            pre.dataset.asHasCopyBtn = '1';
            const currentPos = window.getComputedStyle(pre).position;
            if (currentPos === 'static') pre.style.position = 'relative';

            const btn = document.createElement('button');
            btn.type = 'button';
            btn.className = 'as-auto-copy';
            btn.textContent = '📋 Copiar';
            btn.addEventListener('click', function () {
                let txt = '';
                if (codeEl) {
                    txt = codeEl.textContent || '';
                } else {
                    const clone = pre.cloneNode(true);
                    clone.querySelectorAll('.as-auto-copy').forEach(el => el.remove());
                    txt = clone.textContent || '';
                }
                navigator.clipboard.writeText(txt);
                btn.textContent = '✅ ¡Copiado!';
                setTimeout(() => { btn.textContent = '📋 Copiar'; }, 1200);
            });
            pre.appendChild(btn);
        });
    }

    function inyectarBuscadorSiFalta() {
        if (typeof window.ejecutarBusquedaTotal !== 'function') return;
        if (document.querySelector('input[id^="inpBuscador"]')) return;
        const cont = document.querySelector('main.container, .container');
        if (!cont) return;

        const wrap = document.createElement('div');
        wrap.style.cssText = 'width:100%; margin:0 0 18px 0; background:#0e1015; border-radius:12px; padding:12px 16px; box-shadow:0 8px 24px rgba(0,0,0,0.85); border:1px solid rgba(56,189,248,0.22);';
        wrap.innerHTML = `
            <input type="text" id="inpBuscadorAuto" placeholder="🔍 Buscador rápido en toda la guía ('cabecera', 'enum', 'stateflow', 'lazyrow', 'dropdown', 'navegacion', 'practica')..." style="width:100%; background:#000000; color:#f8fafc; border:1px solid rgba(255,255,255,0.14); border-radius:8px; padding:9px 12px; font-size:0.88rem;">
            <div id="resBuscadorAuto" style="display:none; margin-top:10px;"></div>
        `;
        const subtitle = cont.querySelector('.page-subtitle');
        if (subtitle && subtitle.nextSibling) {
            cont.insertBefore(wrap, subtitle.nextSibling);
        } else {
            cont.prepend(wrap);
        }
        const inp = wrap.querySelector('#inpBuscadorAuto');
        inp.addEventListener('input', function () {
            window.ejecutarBusquedaTotal(this.value, 'resBuscadorAuto');
        });
    }

    document.addEventListener('DOMContentLoaded', function () {
        sincronizarBarraNavegacion();
        inyectarBuscadorSiFalta();
        window.aplicarColoresAndroidStudio();
        inyectarBotonesCopiarEnPre();

        const observer = new MutationObserver(function (mutations) {
            mutations.forEach(function (m) {
                if (m.target && m.target.tagName === 'CODE') {
                    aplicarColoresACode(m.target);
                } else if (m.addedNodes && m.addedNodes.length > 0) {
                    m.addedNodes.forEach(function (node) {
                        if (node.nodeType === 1) {
                            if (node.tagName === 'CODE') aplicarColoresACode(node);
                            else if (node.querySelectorAll) {
                                node.querySelectorAll('pre code').forEach(aplicarColoresACode);
                            }
                        }
                    });
                }
            });
            inyectarBotonesCopiarEnPre();
        });

        observer.observe(document.body, {
            childList: true,
            subtree: true,
            characterData: true
        });
    });
})();
