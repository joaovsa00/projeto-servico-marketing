public record Email(String mensagem) implements ServicoMarketing{

    @Override
    public String enviarMensagem() {
        return "Mensagem enviada com sucesso via E-Mail: "+this.mensagem;
    }
}
