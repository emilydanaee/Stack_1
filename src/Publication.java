public class Publication {
    private int codigo;
    private String titulo;
    private String mensaje;

    public Publication(int codigo, String titulo, String mensaje) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.mensaje = mensaje;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "Publicaciòn: \n" +
                " Código: " + codigo +
                " Título: " + titulo +
                " Mensaje: " + mensaje + '\n' ;
    }

}
