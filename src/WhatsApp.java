public record WhatsApp(String mensagem) implements ServicoMarketing{

    @Override
    public String enviarMensagem() {
        return "Mensagem enviada com sucesso via WhatsApp: "+this.mensagem;
    }
}
