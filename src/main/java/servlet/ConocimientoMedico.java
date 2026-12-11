package servlet;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Motor local de conocimiento general de COMFEY.
 * No diagnostica, no prescribe medicamentos y no reemplaza una valoración clínica.
 */
public final class ConocimientoMedico {

    private ConocimientoMedico() {}

    private static final class Tema {
        final String respuesta;
        final String[] palabras;
        Tema(String respuesta, String... palabras) {
            this.respuesta = respuesta;
            this.palabras = palabras;
        }
    }

    private static final List<Tema> TEMAS = new ArrayList<>();

    static {
        agregar("El dolor de cabeza puede relacionarse con tensión muscular, falta de sueño, deshidratación, problemas visuales, infecciones o migraña. Importa saber dónde duele, cuánto lleva, qué tan intenso es y si hay náuseas, fiebre o sensibilidad a la luz. Si es nuevo, recurrente o interfiere con tus actividades, consulta a un profesional.",
            "dolor de cabeza", "cefalea", "migraña", "me duele la cabeza");
        agregar("El dolor en un dedo puede aparecer por golpes, torceduras, sobreuso, inflamación de tendones o articulaciones, irritación de nervios o infección. Observa si hay hinchazón, enrojecimiento, calor, deformidad, herida o dificultad para moverlo. Si hay deformidad, pérdida de sensibilidad, cambio de color, dolor fuerte o sospecha de fractura, busca valoración pronto.",
            "dedo", "dedos", "falange", "uña", "unas");
        agregar("El dolor de muñeca puede relacionarse con movimientos repetitivos, esfuerzo, torcedura, tendinitis o compresión de nervios. Descansa de la actividad que lo provoca y observa si hay hormigueo, debilidad o hinchazón. Si hubo golpe importante, deformidad o pérdida de fuerza o sensibilidad, requiere valoración.",
            "muñeca", "muneca", "tunel carpiano");
        agregar("El dolor de mano puede tener origen muscular, articular, tendinoso o nervioso. Identifica si afecta una zona o toda la mano, si aparece al moverla y si hay hormigueo o pérdida de fuerza. Si aparece de repente junto con debilidad de un lado del cuerpo o dificultad para hablar, es una urgencia.",
            "dolor de mano", "mano", "palma");
        agregar("El dolor de brazo puede deberse a esfuerzo muscular, tendones, articulaciones o nervios. Si se acompaña de presión en el pecho, falta de aire, sudor frío, náuseas o desmayo, solicita atención de urgencia. Si persiste o limita el movimiento, consulta.",
            "dolor de brazo", "brazo", "biceps", "bíceps", "antebrazo");
        agregar("El dolor de hombro puede aparecer por sobrecarga, tendinitis, bursitis, lesión o problemas del cuello. Evita forzar el movimiento que lo empeora. Si hubo traumatismo, deformidad, pérdida marcada de movilidad o dolor acompañado de síntomas en el pecho, busca atención.",
            "hombro", "manguito rotador");
        agregar("El dolor de cuello puede relacionarse con postura, tensión muscular, esfuerzo o irritación nerviosa. Cambia de postura con frecuencia y evita movimientos bruscos. Si aparece tras un accidente, con fiebre y rigidez intensa, debilidad, pérdida de sensibilidad o dolor de cabeza súbito intenso, busca atención médica.",
            "cuello", "cervical", "nuca");
        agregar("El dolor de espalda puede tener causas musculares, articulares o nerviosas. Importa saber si está en la parte alta, media o baja, si baja hacia una pierna y si comenzó después de un esfuerzo. Debilidad nueva en las piernas, pérdida del control de vejiga o intestino, adormecimiento en la zona genital o dolor tras un accidente requieren atención urgente.",
            "espalda", "espalda baja", "lumbalgia", "lumbar", "dorsal", "columna");
        agregar("El dolor de rodilla puede relacionarse con sobrecarga, lesión de ligamentos o meniscos, tendones o articulaciones. Si no puedes apoyar la pierna, la rodilla está muy hinchada, deformada, roja y caliente o tienes fiebre, busca valoración. Si persiste, consulta.",
            "rodilla", "menisco", "ligamento cruzado");
        agregar("El dolor de tobillo o pie puede aparecer por torceduras, sobrecarga, calzado, tendones o articulaciones. Si no puedes apoyar, hay deformidad, hinchazón importante, herida o cambio de color, busca atención. Si se repite, necesita valoración.",
            "tobillo", "talon", "talón", "planta del pie", "empeine", "pie", "pies");
        agregar("El dolor muscular puede aparecer después de ejercicio, esfuerzo, tensión o infecciones. Descansa de la actividad intensa y observa si mejora. Dolor muscular muy intenso con debilidad marcada, fiebre alta, hinchazón importante u orina muy oscura necesita atención médica.",
            "dolor muscular", "mialgia", "calambres", "calambre");
        agregar("El dolor de articulaciones puede relacionarse con sobrecarga, lesiones, artrosis, artritis o infecciones. Anota qué articulaciones duelen, si hay rigidez matutina, hinchazón o calor. Una articulación muy roja, caliente y dolorosa, especialmente con fiebre, requiere valoración rápida.",
            "articulaciones", "articulacion", "articulación", "artritis", "artrosis", "dolor articular");
        agregar("La fiebre suele ser una respuesta del cuerpo a infecciones u otras causas. Mide la temperatura con un termómetro, mantén una hidratación adecuada y observa los demás síntomas. Confusión, dificultad para respirar, convulsiones, rigidez intensa de cuello, deshidratación importante o empeoramiento rápido requieren atención urgente.",
            "fiebre", "temperatura alta", "febril", "calentura");
        agregar("La tos puede deberse a infecciones respiratorias, alergias, asma, reflujo o irritantes. Importa saber cuánto lleva, si es seca o con flema y si hay fiebre o dificultad respiratoria. Tos con sangre, falta de aire, dolor de pecho o deterioro rápido requiere atención.",
            "tos", "flema", "esputo", "toser");
        agregar("La congestión nasal y los estornudos pueden aparecer con resfriados, alergias o irritación. Observa si hay picazón, secreción, fiebre o dolor facial. Si hay dificultad para respirar, hinchazón alrededor de los ojos o dolor intenso, consulta pronto.",
            "congestion nasal", "nariz tapada", "estornudos", "moqueo", "rinitis");
        agregar("El dolor de garganta puede deberse a virus, bacterias, alergias, sequedad o irritación. La mayoría de los cuadros leves mejora con el tiempo y líquidos. Dificultad para respirar o tragar saliva, babeo, voz muy apagada o hinchazón importante requieren atención urgente.",
            "garganta", "amigdalas", "amígdalas", "faringitis", "dolor al tragar");
        agregar("El dolor de oído puede relacionarse con infección, presión, cerumen o problemas de mandíbula. Evita introducir objetos o gotas no indicadas en el oído. Si hay fiebre alta, secreción, pérdida súbita de audición, hinchazón detrás de la oreja o dolor intenso, consulta pronto.",
            "oido", "oído", "otalgia", "zumbido");
        agregar("El dolor de ojos, enrojecimiento o picazón puede relacionarse con sequedad, alergias, infección o irritación. No frotes los ojos ni compartas toallas. Dolor ocular intenso, pérdida o cambio súbito de visión, sensibilidad intensa a la luz o lesión química requieren atención urgente.",
            "ojo", "ojos", "vista", "vision borrosa", "visión borrosa", "conjuntivitis");
        agregar("El dolor dental puede deberse a caries, inflamación de encías, infección o una pieza fracturada. La valoración odontológica es importante porque el dolor puede empeorar aunque disminuya temporalmente. Hinchazón de cara o cuello, fiebre o dificultad para tragar o respirar requieren atención urgente.",
            "diente", "dientes", "muela", "muelas", "encías", "encias");
        agregar("El dolor abdominal tiene muchas causas, desde gases o estreñimiento hasta infecciones u otros problemas que necesitan valoración. Ubica el dolor, cuándo comenzó y si hay vómito, diarrea, fiebre o cambios al orinar. Dolor intenso, abdomen rígido, desmayo, sangre en vómito o heces, o embarazo posible con dolor requieren atención urgente.",
            "dolor abdominal", "dolor de estomago", "dolor de estómago", "barriga", "vientre", "abdomen");
        agregar("La acidez o ardor estomacal puede relacionarse con reflujo. Algunas personas notan relación con comidas abundantes, acostarse después de comer o ciertos alimentos. Si ocurre con frecuencia, dificulta tragar, produce pérdida de peso involuntaria, vómitos persistentes o heces negras, consulta.",
            "acidez", "agruras", "reflujo", "ardor estomacal", "ardor en el pecho");
        agregar("Los gases y la distensión abdominal pueden relacionarse con alimentos, tragar aire, estreñimiento o intolerancias. Observa qué comidas lo desencadenan y si cambia el hábito intestinal. Dolor intenso, vómitos persistentes, fiebre o abdomen muy distendido requieren valoración.",
            "gases", "hinchazon abdominal", "hinchazón abdominal", "distension", "distensión");
        agregar("El estreñimiento puede relacionarse con poca fibra, hidratación insuficiente, cambios de rutina, medicamentos o algunas enfermedades. Aumentar gradualmente alimentos ricos en fibra, líquidos y movimiento puede ayudar si no hay restricciones médicas. Sangre en heces, dolor intenso, vómitos o incapacidad para expulsar gases requieren atención.",
            "estrenimiento", "estreñimiento", "no puedo evacuar", "heces duras");
        agregar("La diarrea puede causar pérdida de agua y sales. Mantén la hidratación; una solución de rehidratación oral puede ser útil según las indicaciones del producto o de un profesional. Sangre en heces, fiebre alta, dolor intenso, poca orina, mareo importante o incapacidad para beber requieren atención.",
            "diarrea", "heces liquidas", "heces líquidas");
        agregar("Las náuseas y los vómitos pueden aparecer por infecciones, alimentos, migraña, embarazo, medicamentos u otras causas. Toma líquidos en sorbos pequeños si puedes tolerarlos. Vómitos persistentes, sangre, dolor intenso, confusión o signos de deshidratación requieren atención.",
            "nausea", "náusea", "vomito", "vómito", " ganas de vomitar");
        agregar("La pérdida de apetito puede relacionarse con infecciones, estrés, problemas digestivos, medicamentos u otras condiciones. Si dura varios días, se acompaña de pérdida de peso involuntaria o impide comer y beber, consulta a un profesional.",
            "sin apetito", "falta de apetito", "no tengo hambre", "perdi el apetito");
        agregar("El mareo puede describir sensación de giro, inestabilidad o sensación de desmayo, y sus causas son distintas. Siéntate o recuéstate para evitar caídas y no conduzcas mientras dure. Desmayo, dolor de pecho, dificultad para hablar, debilidad de un lado o dolor de cabeza súbito intenso son señales de urgencia.",
            "mareo", "mareado", "mareada", "vertigo", "vértigo", "inestabilidad");
        agregar("El cansancio puede relacionarse con sueño insuficiente, estrés, anemia, infecciones, alteraciones hormonales u otras causas. Si es persistente, intenso o afecta la vida diaria, conviene una evaluación profesional. Si aparece de forma súbita con dolor de pecho, falta de aire o desmayo, busca urgencias.",
            "cansancio", "fatiga", "agotamiento", "debilidad", "sin energia", "sin energía");
        agregar("La dificultad para dormir puede relacionarse con horarios irregulares, estrés, cafeína, pantallas o problemas de salud. Mantener horarios estables y un ambiente tranquilo puede favorecer el sueño. Si persiste o afecta mucho el día, consulta.",
            "insomnio", "no puedo dormir", "no duermo", "problemas para dormir");
        agregar("La ansiedad puede producir preocupación intensa y síntomas físicos como palpitaciones, tensión, sudoración o respiración rápida. Hablar con alguien de confianza y buscar apoyo profesional puede ayudar. Si los síntomas son nuevos, intensos o se parecen a una urgencia física, no asumas que son ansiedad: busca valoración.",
            "ansiedad", "ataque de panico", "ataque de pánico", "nervios", "preocupacion excesiva");
        agregar("La presión arterial puede variar durante el día y una sola medición no siempre define un problema. Mídela siguiendo las instrucciones del equipo, en reposo y con el brazalete adecuado. Una lectura muy alta acompañada de dolor de pecho, falta de aire, alteración visual, confusión o debilidad requiere urgencias.",
            "presion arterial", "presión arterial", "hipertension", "hipertensión", "tension alta", "tensión alta");
        agregar("La presión arterial baja puede producir mareo, debilidad o sensación de desmayo, aunque algunas personas no tienen síntomas. Si hay desmayo, confusión, piel fría, dolor de pecho o dificultad para respirar, busca atención urgente. Las mediciones repetidamente bajas con síntomas deben valorarse.",
            "presion baja", "presión baja", "hipotension", "hipotensión");
        agregar("Las palpitaciones son la sensación de que el corazón late rápido, fuerte o irregular. Pueden relacionarse con estrés, cafeína, fiebre, anemia, medicamentos o alteraciones del ritmo. Si se acompañan de dolor de pecho, falta de aire, desmayo o mareo intenso, busca urgencias.",
            "palpitaciones", "corazon acelerado", "corazón acelerado", "latidos irregulares", "taquicardia");
        agregar("La falta de aire puede tener causas respiratorias, cardíacas, infecciosas u otras. Si es intensa, aparece de repente, impide hablar con normalidad o se acompaña de labios azulados, dolor de pecho, confusión o desmayo, solicita atención de urgencia inmediatamente.",
            "falta de aire", "me falta el aire", "dificultad para respirar", "ahogo", "no puedo respirar");
        agregar("El dolor de pecho puede tener causas musculares, digestivas, pulmonares o cardíacas y no es posible distinguirlas con seguridad solo por chat. Si es nuevo, intenso, opresivo o se acompaña de falta de aire, sudor frío, náuseas, desmayo o dolor hacia brazo, espalda o mandíbula, llama a emergencias.",
            "dolor de pecho", "dolor en el pecho", "opresion en el pecho", "opresión en el pecho");
        agregar("El hormigueo o adormecimiento puede deberse a presión sobre un nervio, postura, problemas circulatorios u otras causas. Si aparece de repente en un lado del cuerpo, junto con debilidad, cara caída, dificultad para hablar o pérdida de visión, es una urgencia. Si persiste o se repite, consulta.",
            "hormigueo", "adormecimiento", "entumecimiento", "se me duerme", "cosquilleo");
        agregar("La hinchazón puede tener causas locales como golpes o inflamación, y también causas generales. Importa dónde aparece y si afecta una o ambas extremidades. Hinchazón repentina de labios o lengua, dificultad respiratoria, o una pierna hinchada y dolorosa de forma nueva requieren atención urgente.",
            "hinchazon", "hinchazón", "inflamacion", "inflamación", "edema");
        agregar("Una erupción o sarpullido puede deberse a alergias, irritación, infecciones u otras condiciones. Evita rascarte y observa si se extiende, duele, pica o aparece con fiebre. Hinchazón de lengua o garganta, dificultad respiratoria, ampollas extensas o manchas moradas que no palidecen requieren atención urgente.",
            "sarpullido", "ronchas", "erupcion", "erupción", "manchas en la piel", "picazon", "picazón");
        agregar("El acné es frecuente y se relaciona con cambios hormonales, obstrucción de poros e inflamación. Evita exprimir las lesiones o usar productos irritantes. Si deja cicatrices, es doloroso o afecta tu bienestar, un profesional puede orientar el tratamiento.",
            "acne", "acné", "espinillas", "barros", "granitos");
        agregar("La caída del cabello puede relacionarse con genética, cambios hormonales, estrés, enfermedades, deficiencias nutricionales o medicamentos. Si es repentina, en parches, se acompaña de cambios en el cuero cabelludo o continúa, consulta para identificar la causa.",
            "caida del cabello", "caída del cabello", "se me cae el pelo", "alopecia");
        agregar("La picazón puede deberse a resequedad, alergias, picaduras, infecciones o enfermedades de la piel. Evita rascarte y suspende productos nuevos que parezcan desencadenarla. Si hay hinchazón de cara o lengua, dificultad para respirar o una reacción extensa y rápida, busca urgencias.",
            "picazon", "picazón", "comezon", "comezón", "me pica");
        agregar("Las molestias al orinar, como ardor o urgencia, pueden relacionarse con infección urinaria, irritación u otras causas. Bebe líquidos de forma habitual si no tienes restricción médica y solicita valoración, especialmente si hay fiebre, dolor en la espalda o costado, sangre en orina o embarazo.",
            "ardor al orinar", "duele al orinar", "infeccion urinaria", "infección urinaria", "orino mucho", "urgencia urinaria");
        agregar("La sangre en la orina no debe ignorarse, aunque sea poca o no duela. Puede tener distintas causas y requiere valoración médica. Si hay coágulos, dificultad para orinar, dolor intenso, fiebre o debilidad importante, busca atención urgente.",
            "sangre en la orina", "orina con sangre", "hematuria");
        agregar("El dolor en la zona lumbar o en un costado puede relacionarse con músculos, vías urinarias o riñones, entre otras causas. Si hay fiebre, vómitos, sangre en orina o dolor intenso, busca valoración pronto.",
            "dolor de rinon", "dolor de riñon", "dolor en el costado", "costado");
        agregar("Los cambios en el color o aspecto de la orina pueden relacionarse con hidratación, alimentos, vitaminas, medicamentos o enfermedades. Si persisten, aparece sangre, dolor, fiebre o cambios importantes en la cantidad de orina, consulta.",
            "orina oscura", "orina turbia", "orina espumosa", "orino poco");
        agregar("La menstruación puede acompañarse de cólicos, cambios de ánimo y sensibilidad mamaria. Un dolor incapacitante, sangrado muy abundante, desmayo, fiebre o posibilidad de embarazo con dolor o sangrado requiere valoración.",
            "menstruacion", "menstruación", "periodo", "regla", "colicos menstruales", "cólicos menstruales");
        agregar("Un retraso menstrual puede relacionarse con embarazo, estrés, cambios de peso, ejercicio, alteraciones hormonales o enfermedades. Si existe posibilidad de embarazo, una prueba siguiendo sus instrucciones puede aclararlo. Si hay dolor abdominal intenso, desmayo o sangrado abundante, busca urgencias.",
            "retraso menstrual", "no me llega", "falta de regla", "periodo retrasado");
        agregar("El flujo vaginal puede variar durante el ciclo. Cambios con olor fuerte, picazón, ardor, dolor pélvico o fiebre pueden indicar una infección y necesitan valoración. Evita automedicarte o realizar duchas vaginales.",
            "flujo vaginal", "flujo", "olor vaginal", "picazon vaginal", "picazón vaginal");
        agregar("El dolor testicular, especialmente si aparece de repente y es intenso, puede ser una urgencia que necesita evaluación inmediata. No esperes a que desaparezca por sí solo. También requiere valoración si hay hinchazón, náuseas, fiebre o lesión.",
            "dolor testicular", "dolor en los testiculos", "dolor en los testículos", "testiculo hinchado", "testículo hinchado");
        agregar("La disfunción eréctil puede relacionarse con estrés, sueño, salud vascular, hormonas, medicamentos o factores emocionales. Si ocurre repetidamente, un profesional puede evaluar las causas y opciones seguras. Evita productos o medicamentos sin indicación.",
            "disfuncion erectil", "disfunción eréctil", "problemas de ereccion", "problemas de erección");
        agregar("La diabetes es una condición en la que la glucosa en sangre permanece elevada por problemas con la insulina. Puede causar sed y orina frecuentes, hambre, cansancio o visión borrosa, aunque a veces no produce síntomas. El diagnóstico requiere pruebas de laboratorio y valoración profesional.",
            "diabetes", "azucar alta", "azúcar alta", "glucosa alta");
        agregar("La glucosa baja puede causar sudoración, temblor, hambre, palpitaciones, confusión o debilidad, especialmente en personas que usan medicamentos para la diabetes. Si hay pérdida de conciencia, convulsiones o no puede tragar con seguridad, es una emergencia: no administres alimentos por la boca y solicita ayuda inmediata.",
            "hipoglucemia", "azucar baja", "azúcar baja", "glucosa baja");
        agregar("La anemia significa que la sangre tiene menos hemoglobina de la adecuada. Puede producir cansancio, palidez, falta de aire con esfuerzo, mareo o palpitaciones. Se confirma con análisis de sangre y debe investigarse la causa; no tomes hierro sin indicación.",
            "anemia", "hemoglobina baja", "hierro bajo");
        agregar("La migraña puede causar dolor de cabeza moderado o intenso, a veces pulsátil, con náuseas y sensibilidad a la luz o al sonido. Algunas personas presentan aura visual o sensitiva. Un dolor súbito extremo, síntomas neurológicos nuevos o fiebre con rigidez de cuello requieren atención urgente.",
            "migraña", "aura", "dolor pulsatil");
        agregar("El asma produce inflamación y estrechamiento variable de las vías respiratorias, con silbidos, tos, opresión o falta de aire. Sigue el plan indicado por tu profesional. Si la respiración es muy difícil, no puedes hablar frases completas o el tratamiento de rescate indicado no ayuda, busca urgencias.",
            "asma", "sibilancias", "silbido al respirar", "pitos en el pecho");
        agregar("Las alergias pueden causar estornudos, picazón, ronchas, ojos llorosos o congestión. Identificar y evitar el desencadenante puede ayudar. Hinchazón de lengua o garganta, dificultad para respirar, mareo intenso o desmayo pueden indicar una reacción grave: llama a emergencias.",
            "alergia", "alergias", "reaccion alergica", "reacción alérgica");
        agregar("La gripe y el resfriado son infecciones respiratorias; pueden compartir tos, congestión, dolor de garganta y malestar. Descanso e hidratación ayudan a sobrellevar cuadros leves. La falta de aire, dolor de pecho, confusión o empeoramiento marcado requieren atención.",
            "gripe", "gripa", "resfriado", "influenza");
        agregar("La COVID-19 puede causar fiebre, tos, dolor de garganta, congestión, cansancio y cambios en olfato o gusto, entre otros síntomas. Las pruebas y recomendaciones locales ayudan a orientar qué hacer. Dificultad respiratoria, dolor de pecho persistente, confusión o labios azulados requieren urgencias.",
            "covid", "covid 19", "coronavirus");
        agregar("La varicela suele causar fiebre y una erupción con ampollas que pican. Es contagiosa. Evita el contacto con personas vulnerables y consulta para confirmar el diagnóstico y recibir indicaciones, especialmente en embarazo, inmunosupresión o enfermedad intensa.",
            "varicela");
        agregar("El dengue puede producir fiebre, dolor de cabeza, dolor muscular o articular, náuseas y sarpullido. Evita automedicarte; algunos medicamentos pueden aumentar el riesgo de sangrado. Dolor abdominal intenso, vómitos persistentes, sangrado, somnolencia marcada o dificultad respiratoria son señales de alarma y requieren atención urgente.",
            "dengue", "dolor detras de los ojos", "dolor detrás de los ojos");
        agregar("La malaria o paludismo puede causar fiebre, escalofríos, sudoración, dolor de cabeza y malestar, y requiere diagnóstico y tratamiento oportunos. Si has estado en una zona de riesgo y tienes fiebre, busca valoración médica pronto.",
            "malaria", "paludismo", "escalofrios");
        agregar("La tuberculosis puede causar tos persistente, fiebre, sudoración nocturna, pérdida de peso o sangre al toser. Tiene tratamiento, pero requiere pruebas y seguimiento profesional. Si sospechas exposición o tienes tos prolongada, consulta.",
            "tuberculosis", "tos por semanas", "sudoracion nocturna", "sudoración nocturna");
        agregar("La hepatitis es una inflamación del hígado que puede tener causas virales, medicamentosas u otras. Puede producir cansancio, náuseas, dolor abdominal, orina oscura o piel y ojos amarillos. La ictericia requiere valoración médica.",
            "hepatitis", "piel amarilla", "ojos amarillos", "ictericia");
        agregar("La gastritis es inflamación del revestimiento del estómago y puede causar ardor o dolor en la parte alta del abdomen, náuseas o sensación de llenura. Tiene distintas causas, por lo que conviene evitar automedicarse y consultar si es persistente. Vómito con sangre o heces negras son urgencias.",
            "gastritis");
        agregar("La infección urinaria puede causar ardor al orinar, urgencia, necesidad frecuente de ir al baño y dolor bajo abdominal. Fiebre, escalofríos, dolor en la espalda o costado, vómitos o embarazo requieren evaluación pronta.",
            "cistitis", "infeccion de orina", "infección de orina");
        agregar("La infección de oído puede causar dolor, sensación de presión, fiebre o disminución de audición. No introduzcas objetos ni uses gotas sin saber si el tímpano está íntegro. Secreción, hinchazón detrás de la oreja o dolor intenso requieren valoración.",
            "otitis");
        agregar("La sinusitis puede producir congestión, presión o dolor facial, secreción nasal y disminución del olfato. Muchas infecciones son virales. Síntomas intensos, persistentes, fiebre alta, hinchazón alrededor de los ojos o cambios visuales requieren valoración.",
            "sinusitis");
        agregar("La osteoporosis debilita los huesos y aumenta el riesgo de fracturas; a menudo no produce síntomas hasta que ocurre una fractura. La evaluación depende de edad, antecedentes y factores de riesgo. Un profesional puede indicar estudios y medidas preventivas.",
            "osteoporosis");
        agregar("La artritis reumatoide es una enfermedad autoinmune que puede causar dolor, hinchazón y rigidez articular, a menudo en varias articulaciones y al despertar. El diagnóstico temprano y el seguimiento especializado ayudan a prevenir daño articular.",
            "artritis reumatoide", "reumatoide");
        agregar("La artrosis es un problema de las articulaciones que puede causar dolor relacionado con el movimiento y rigidez. El manejo depende de la articulación y de cada persona; la valoración permite descartar otras causas y orientar actividad física y tratamiento.",
            "artrosis", "desgaste de articulaciones");
        agregar("La tiroides produce hormonas que regulan distintas funciones del cuerpo. Alteraciones pueden asociarse con cambios de energía, peso, temperatura, ritmo cardíaco o tránsito intestinal. Se estudian con análisis y valoración; los síntomas por sí solos no confirman una enfermedad tiroidea.",
            "tiroides", "hipotiroidismo", "hipertiroidismo");
        agregar("El colesterol elevado normalmente no causa síntomas, pero puede aumentar el riesgo cardiovascular. Se detecta mediante análisis y se interpreta junto con otros factores de riesgo. Un profesional puede orientar alimentación, actividad y, si corresponde, tratamiento.",
            "colesterol", "trigliceridos", "triglicéridos");
        agregar("La obesidad es una condición de salud compleja influida por múltiples factores biológicos, sociales y ambientales. La atención debe ser respetuosa y centrada en la salud, no en juicios sobre la apariencia. Un profesional puede ayudar a evaluar riesgos y opciones sostenibles.",
            "obesidad", "sobrepeso");
        agregar("La deshidratación ocurre cuando el cuerpo pierde más líquido del que recibe. Puede causar sed, boca seca, orina escasa u oscura y mareo. Confusión, desmayo, incapacidad para beber o muy poca orina requieren atención urgente.",
            "deshidratacion", "deshidratación", "sed intensa", "boca seca");
        agregar("Una quemadura debe evaluarse según su profundidad, extensión y ubicación. Enfría la zona con agua corriente fresca, no hielo, y no apliques remedios caseros. Quemaduras extensas, profundas, eléctricas, químicas o en cara, manos, genitales o articulaciones necesitan atención médica.",
            "quemadura", "me queme", "me quemé");
        agregar("Una herida debe limpiarse con agua corriente limpia y cubrirse con un apósito limpio. Busca atención si es profunda, no deja de sangrar, fue causada por mordedura o un objeto sucio, tiene signos de infección o no tienes al día la vacunación contra tétanos.",
            "herida", "corte", "cortada", "raspon", "raspón");
        agregar("Una picadura suele causar dolor, enrojecimiento o picazón local. Lava la zona y observa la evolución. Dificultad para respirar, hinchazón de labios o lengua, mareo intenso o ronchas generalizadas pueden ser una reacción grave y requieren emergencias.",
            "picadura", "me pico un insecto", "me picó un insecto", "mordedura");
        agregar("Una fractura puede causar dolor, hinchazón, deformidad o dificultad para usar la zona, pero no siempre es evidente. Evita mover o enderezar la parte lesionada y busca valoración. Si hay herida profunda, deformidad importante, pérdida de sensibilidad o cambio de color, es urgente.",
            "fractura", "hueso roto", "creo que me fracture", "creo que me fracturé");
        agregar("Un esguince es una lesión de los ligamentos alrededor de una articulación. Puede causar dolor, hinchazón y dificultad para apoyar o mover. Si no puedes usar la articulación, hay deformidad o dolor intenso, se necesita valoración para descartar fractura.",
            "esguince", "torcedura");
        agregar("Los primeros auxilios consisten en proteger a la persona y pedir ayuda adecuada. Ante una emergencia, verifica que el lugar sea seguro, llama al número local de emergencias y sigue las instrucciones del operador. No realices procedimientos para los que no estás capacitado.",
            "primeros auxilios", "que hago en una emergencia", "qué hago en una emergencia");
        agregar("Los medicamentos pueden tener efectos secundarios, contraindicaciones e interacciones. COMFEY no debe indicar qué fármaco tomar ni dosis sin conocer la historia clínica y sin valoración profesional. Sigue la fórmula y el prospecto; consulta a un médico o farmacéutico antes de combinar o suspender medicamentos.",
            "medicamento", "medicamentos", "pastilla", "pastillas", "que puedo tomar", "qué puedo tomar", "dosis", "antibiotico", "antibiótico");
        agregar("Los antibióticos sirven contra ciertas infecciones bacterianas, no contra virus como el resfriado común o la gripe. Usarlos sin indicación puede causar efectos adversos y resistencia bacteriana. No uses sobrantes ni compartas antibióticos; sigue la prescripción profesional.",
            "antibioticos", "antibióticos", "amoxicilina", "azitromicina");
        agregar("Las vacunas entrenan al sistema inmunitario para reconocer ciertos microorganismos y ayudan a prevenir enfermedades o sus complicaciones. El esquema depende de la edad, antecedentes, embarazo, ocupación y recomendaciones nacionales. Consulta el programa oficial de vacunación.",
            "vacuna", "vacunas", "vacunacion", "vacunación", "esquema de vacunacion");
        agregar("La presión, el pulso, la temperatura, la frecuencia respiratoria y la saturación de oxígeno son signos vitales. Su interpretación depende de edad, contexto, actividad y condiciones de salud. Una cifra aislada no sustituye una evaluación clínica.",
            "signos vitales", "pulso", "frecuencia cardiaca", "frecuencia cardíaca", "saturacion", "saturación", "oxigeno", "oxígeno");
        agregar("Un hemograma analiza componentes de la sangre como glóbulos rojos, glóbulos blancos, hemoglobina y plaquetas. Los resultados se interpretan con rangos del laboratorio, edad, síntomas y antecedentes. Comparte los valores y unidades si quieres que te explique qué mide cada apartado, sin sustituir al profesional.",
            "hemograma", "cuadro hematico", "cuadro hemático", "globulos rojos", "glóbulos rojos", "leucocitos", "plaquetas");
        agregar("Un examen de orina puede aportar información sobre hidratación, sangre, proteínas, glucosa y señales de infección, entre otros aspectos. El resultado debe interpretarse junto con síntomas y forma de recolección. Puedes compartir los valores sin datos personales para explicar qué significa cada término.",
            "examen de orina", "uroanalisis", "uroanálisis", "parcial de orina");
        agregar("Una radiografía utiliza rayos X para obtener imágenes de ciertas estructuras, especialmente huesos y tórax. El informe debe interpretarlo el profesional que conoce tus síntomas. Si compartes el texto del informe sin datos personales, puedo explicar los términos generales.",
            "radiografia", "radiografía", "rayos x", "placa");
        agregar("Una ecografía utiliza ondas de sonido para crear imágenes de órganos y tejidos. El significado de los hallazgos depende del motivo del examen y de la valoración clínica. Puedo ayudarte a entender términos de un informe si compartes su texto sin datos personales.",
            "ecografia", "ecografía", "ultrasonido");
        agregar("Una resonancia magnética produce imágenes detalladas mediante campos magnéticos y ondas de radio. El informe no se interpreta de forma aislada: debe relacionarse con síntomas y examen físico. Puedo explicar el vocabulario del informe si lo compartes sin información personal.",
            "resonancia magnetica", "resonancia magnética", "rm");
        agregar("Una tomografía utiliza rayos X y procesamiento informático para obtener imágenes del cuerpo. La indicación y el resultado deben revisarse con el profesional tratante. Puedo explicar términos generales de un informe anonimizado.",
            "tomografia", "tomografía", "tac");
        agregar("La prevención incluye vacunación al día, higiene de manos, alimentación variada, actividad física adecuada, sueño suficiente, evitar tabaco y vapeo, protección solar y controles preventivos según edad y antecedentes. Las medidas concretas dependen de cada persona.",
            "como prevenir enfermedades", "cómo prevenir enfermedades", "prevencion", "prevención", "vida saludable");
        agregar("La alimentación saludable se basa en variedad y equilibrio: frutas, verduras, legumbres, cereales integrales, fuentes de proteína y agua, adaptados a la cultura, presupuesto y necesidades de cada persona. No existen dietas únicas para todos; consulta si tienes una condición médica o restricciones.",
            "alimentacion", "alimentación", "nutricion", "nutrición", "dieta saludable", "que debo comer", "qué debo comer");
        agregar("La actividad física regular beneficia el corazón, los músculos, los huesos, el sueño y el bienestar. El tipo e intensidad deben adaptarse a la edad, condición y capacidades. Si aparece dolor de pecho, desmayo o falta de aire intensa durante la actividad, detente y busca atención.",
            "ejercicio", "actividad fisica", "actividad física", "hacer deporte");
        agregar("La salud mental forma parte de la salud general. Cambios persistentes en ánimo, sueño, concentración, apetito o funcionamiento diario merecen apoyo. Hablar con un adulto de confianza y un profesional de salud puede ser un buen primer paso.",
            "salud mental", "depresion", "depresión", "tristeza constante", "estado de animo");
        agregar("Si una persona está en peligro inmediato, tiene dificultad grave para respirar, pierde el conocimiento, presenta convulsiones, sangrado abundante, dolor opresivo en el pecho o signos de accidente cerebrovascular, llama al servicio de emergencias local. En Colombia puedes llamar al 123. No esperes una respuesta del chat.",
            "emergencia", "urgencias", "ambulancia", "accidente cerebrovascular", "acv", "derrame cerebral");
    }

    private static void agregar(String respuesta, String... palabras) {
        TEMAS.add(new Tema(respuesta, palabras));
    }

    public static String responder(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            return "Hola, soy COMFEY. Cuéntame qué te preocupa o qué molestia tienes. Puedes escribirlo con tus propias palabras.";
        }

        String t = normalizar(mensaje);

        if (contieneAlguno(t, "hola", "buenas", "buenos dias", "buenas tardes", "buenas noches")) {
            return "¡Hola! Soy COMFEY. Puedo orientarte sobre síntomas, partes del cuerpo, enfermedades frecuentes, prevención y términos de salud. Cuéntame qué te sucede.";
        }
        if (contieneAlguno(t, "gracias", "muchas gracias")) {
            return "¡Con gusto! Recuerda que puedo ofrecer información general, pero no diagnosticar ni reemplazar una valoración profesional.";
        }
        if (contieneAlguno(t, "adios", "chao", "hasta luego")) {
            return "¡Hasta luego! Cuida tu salud. Puedes volver cuando necesites información general.";
        }

        // Alertas de máxima prioridad: se evalúan antes que cualquier tema.
        if (contieneAlguno(t, "no puedo respirar", "me falta mucho el aire", "labios azules",
                "me estoy ahogando", "perdi el conocimiento", "perdió el conocimiento",
                "convulsion", "convulsiones", "sangrado abundante", "vomito sangre",
                "vomité sangre", "dolor fuerte en el pecho", "presion fuerte en el pecho",
                "cara caida", "cara caída", "no puedo hablar", "debilidad de un lado",
                "me quiero hacer dano", "me quiero hacer daño")) {
            return "Lo que describes puede ser una emergencia. No esperes a que COMFEY lo resuelva por chat. Llama al 123 en Colombia o al número local de emergencias, o pide a alguien cercano que te ayude a llegar a urgencias. Si hay dificultad para respirar, pérdida de conciencia o convulsiones, solicita ayuda inmediata.";
        }

        // Preguntas sobre el propio servicio.
        if (contieneAlguno(t, "que puedes hacer", "que sabes", "para que sirves", "temas puedes responder")) {
            return "Puedo ofrecer información general sobre síntomas y molestias, partes del cuerpo, enfermedades frecuentes, salud digestiva, respiratoria, cardiovascular, piel, salud urinaria y reproductiva, salud mental, prevención, vacunas, signos vitales y términos de exámenes. No puedo diagnosticar ni indicar tratamientos personalizados.";
        }

        // Búsqueda por términos: más de un término puede coincidir; se devuelve el tema más específico.
        Tema mejor = null;
        int mejorPuntaje = 0;
        for (Tema tema : TEMAS) {
            int puntaje = 0;
            for (String palabra : tema.palabras) {
                String p = normalizar(palabra);
                if (!p.isBlank() && t.contains(p)) {
                    puntaje = Math.max(puntaje, p.length());
                }
            }
            if (puntaje > mejorPuntaje) {
                mejorPuntaje = puntaje;
                mejor = tema;
            }
        }
        if (mejor != null) {
            return mejor.respuesta + "\n\nPara orientarte mejor, dime: ¿desde cuándo te sucede, en qué parte exacta, qué intensidad tiene y qué otros síntomas notas? Si es intenso, empeora rápidamente o te preocupa, busca valoración médica.";
        }

        if (contieneAlguno(t, "que significa", "qué significa", "que es", "qué es", "explicame", "explícame", "significado")) {
            return "Puedo explicarte términos médicos y de salud. Escríbeme el término exacto o copia el fragmento del informe (sin nombres, documentos ni datos personales) y te explicaré su significado general.";
        }

        return "Quiero entender mejor lo que te ocurre. COMFEY puede orientarte sobre muchas molestias y temas de salud, pero necesito un poco más de información: ¿qué parte del cuerpo está involucrada, qué sientes exactamente, desde cuándo comenzó y qué otros síntomas tienes? No puedo confirmar diagnósticos ni indicar medicamentos por chat. Si tienes síntomas graves o empeoras rápidamente, busca atención médica.";
    }

    private static boolean contieneAlguno(String texto, String... opciones) {
        for (String opcion : opciones) {
            if (texto.contains(normalizar(opcion))) return true;
        }
        return false;
    }

    private static String normalizar(String texto) {
        String s = Normalizer.normalize(texto.toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
        return s.replaceAll("\\p{M}+", "").replaceAll("\\s+", " ").trim();
    }

    public static int cantidadTemas() {
        return TEMAS.size();
    }
}
