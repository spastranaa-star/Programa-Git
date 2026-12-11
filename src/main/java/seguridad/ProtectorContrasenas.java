package seguridad;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class ProtectorContrasenas {

    private static final int ITERACIONES = 600000;
    private static final int BITS_CLAVE = 256;
    private static final int BYTES_SAL = 16;

    private static final SecureRandom ALEATORIO =
            new SecureRandom();

    private ProtectorContrasenas() {
    }

    public static String generarHash(String contrasena) {

        if (contrasena == null || contrasena.isEmpty()) {
            throw new IllegalArgumentException(
                    "La contraseña no puede estar vacía."
            );
        }

        byte[] sal = new byte[BYTES_SAL];
        ALEATORIO.nextBytes(sal);

        byte[] resultado = derivar(
                contrasena.toCharArray(),
                sal,
                ITERACIONES
        );

        return "pbkdf2$"
                + ITERACIONES + "$"
                + Base64.getEncoder().encodeToString(sal) + "$"
                + Base64.getEncoder().encodeToString(resultado);
    }

    public static boolean verificar(
            String contrasena,
            String hashAlmacenado) {

        if (contrasena == null
                || hashAlmacenado == null) {
            return false;
        }

        try {
            String[] partes = hashAlmacenado.split("\\$", -1);

            if (partes.length != 4
                    || !"pbkdf2".equals(partes[0])) {
                return false;
            }

            int iteraciones = Integer.parseInt(partes[1]);

            if (iteraciones < 100000 || iteraciones > 1000000) {
                return false;
            }

            byte[] sal = Base64.getDecoder().decode(partes[2]);
            byte[] esperado = Base64.getDecoder().decode(partes[3]);

            if (sal.length != BYTES_SAL
                    || esperado.length != BITS_CLAVE / 8) {
                return false;
            }

            byte[] obtenido = derivar(
                    contrasena.toCharArray(),
                    sal,
                    iteraciones
            );

            return MessageDigest.isEqual(esperado, obtenido);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static boolean esHashProtegido(String valor) {
        return valor != null && valor.startsWith("pbkdf2$");
    }

    private static byte[] derivar(
            char[] contrasena,
            byte[] sal,
            int iteraciones) {

        PBEKeySpec especificacion = new PBEKeySpec(
                contrasena,
                sal,
                iteraciones,
                BITS_CLAVE
        );

        try {
            SecretKeyFactory fabrica =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            return fabrica.generateSecret(especificacion).getEncoded();

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(
                    "No se pudo proteger la contraseña.",
                    e
            );

        } finally {
            especificacion.clearPassword();
        }
    }
}
