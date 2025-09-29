public record SMS(String mensagem) implements ServicoMarketing{

    @Override
    public String enviarMensagem() {
        return "Mensagem enviada com sucesso via SMS: "+this.mensagem;
    }
}
