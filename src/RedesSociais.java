public record RedesSociais(String mensagem) implements ServicoMarketing{

    @Override
    public String enviarMensagem() {
        return "Mensagem enviada com sucesso via Redes Sociais: "+this.mensagem;
    }
}
