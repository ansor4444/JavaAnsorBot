package Ansor.uz;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {
    MyBotService myBotService = new MyBotService();

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();
            String firstName = update.getMessage().getChat().getFirstName();
            String lastName = update.getMessage().getChat().getLastName();
            System.out.println("Firstname :" + firstName + "\nLastname :" + lastName + "\nChatId :"
                    + chatId + "\nText :" + text);

            if (text.equals("/start")) {
                try {
                    execute(myBotService.language(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCB3 'Shox Med' kartasi")) {
                try {
                    execute(myBotService.shohmedkartasiUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("qaytishuzbId")){
                try {
                    execute(myBotService.ozbektilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCB3 Накопительный карта 'Shox Med'")) {
                try {
                    execute(myBotService.shohmedkartasiRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCB3 'Shox Med' discount card")) {
                try {
                    execute(myBotService.shohmedkartasiEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCB3 'Shox Med' картаси")) {
                try {
                    execute(myBotService.shohmedkartasiKir(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCDD Fikr-mulohaza \uD83D\uDC4D\uD83D\uDC4E")) {
                try {
                    execute(myBotService.shareContact(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Bekor qilish")) {
                try {
                    execute(myBotService.ozbektilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCDD Отзыв \uD83D\uDC4D\uD83D\uDC4E")) {
                try {
                    execute(myBotService.shareContactRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Отменить")) {
                try {
                    execute(myBotService.rustilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCDD Фикр-мулоҳаза \uD83D\uDC4D\uD83D\uDC4E")) {
                try {
                    execute(myBotService.shareContactKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Бекор қилиш")) {
                try {
                    execute(myBotService.kriltilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCDD Feedback \uD83D\uDC4D\uD83D\uDC4E")) {
                try {
                    execute(myBotService.shareContactEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Cancel")) {
                try {
                    execute(myBotService.ingliztilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE48 Shifokor yozuvini o'qib berish")) {
                try {
                    execute(myBotService.shareContact(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Bekor qilish")) {
                try {
                    execute(myBotService.ozbektilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDE48 Разбор почерка направления")) {
                try {
                    execute(myBotService.shareContactRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Отменить")) {
                try {
                    execute(myBotService.rustilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDE48 Шифокор ёзувини ўқиб бериш")) {
                try {
                    execute(myBotService.shareContactKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Бекор қилиш")) {
                try {
                    execute(myBotService.kriltilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDE48 Decode doctor's handwritings")) {
                try {
                    execute(myBotService.shareContactEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("❌ Cancel")) {
                try {
                    execute(myBotService.ingliztilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83E\uDDFE Qabul")) {
                try {
                    execute(myBotService.qabulUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83E\uDDFE Запись")) {
                try {
                    execute(myBotService.qabulRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83E\uDDFE Appointment")) {
                try {
                    execute(myBotService.qabulEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83E\uDDFE Қабул")) {
                try {
                    execute(myBotService.qabulKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("tavsilotId")) {
                try {
                    execute(myBotService.electronKartaUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("✅ Natijalar")){
                try {
                    execute(myBotService.resultsUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("✅ Натижалар")){
                try {
                    execute(myBotService.resultsKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("✅ Результаты")){
                try {
                    execute(myBotService.resultsRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("✅ Results")){
                try {
                    execute(myBotService.resultsEnglish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDD0E Xizmatlarni qidirish (narx)")){
                try {
                    execute(myBotService.xizmatlarniQidirishUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDD0E Поиск услуг (цены)")){
                try {
                    execute(myBotService.xizmatlarniQidirishRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDD0E Хизматларни қидириш (нарх)")){
                try {
                    execute(myBotService.xizmatlarniQidirishKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDD0E Search for services (price)")){
                try {
                    execute(myBotService.xizmatlarniQidirishEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCF2 Qo'ng'iroq buyurtma qilish")){
                try {
                    execute(myBotService.shareContact(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCF2 Request a call")){
                try {
                    execute(myBotService.shareContactEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCF2 Қўнғироқ буюртма қилиш")){
                try {
                    execute(myBotService.shareContactKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCF2 Перезвонить мне")){
                try {
                    execute(myBotService.shareContactRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE91 Tez yordamni chaqirish")){
                try {
                    execute(myBotService.shareContact(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDE91 Call an ambulance")){
                try {
                    execute(myBotService.shareContactEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE91 Тез ёрдамни чақириш")){
                try {
                    execute(myBotService.shareContactKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE91 Вызвать скорую")){
                try {
                    execute(myBotService.shareContactRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("☎\uFE0F Biz bilan bog'lanish")){
                try {
                    execute(myBotService.boglanishUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("☎\uFE0F Биз билан боғланиш")){
                try {
                    execute(myBotService.boglanishKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("☎\uFE0F Наши контакты")){
                try {
                    execute(myBotService.boglanishRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("☎\uFE0F Our contacts")){
                try {
                    execute(myBotService.boglanishEnglish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (text.equals("\uD83D\uDCCD Bizning manzillarimiz")){
                try {
                    execute(myBotService.mahalllaUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCCD Бизнинг манзилларимиз")){
                try {
                    execute(myBotService.mahalllaKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCCD Наши локации")){
                try {
                    execute(myBotService.mahalllaRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDCCD Our locations")){
                try {
                    execute(myBotService.mahalllaEnglish(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("⬅\uFE0F Qaytish")){
                try {
                    execute(myBotService.ozbektilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("⬅\uFE0F Back")){
                try {
                    execute(myBotService.ingliztilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("⬅\uFE0F Қайтиш")){
                try {
                    execute(myBotService.kriltilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("⬅\uFE0F Вернуться")){
                try {
                    execute(myBotService.rustilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE9A\uD83D\uDD2C Ko'chib yuruvchi laboratoriya")){
                try {
                    execute(myBotService.shareContact(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE9A\uD83D\uDD2C Выездная лаборатория")){
                try {
                    execute(myBotService.shareContactRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE9A\uD83D\uDD2C Кўчиб юрувчи лаборатория")){
                try {
                    execute(myBotService.shareContactKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83D\uDE9A\uD83D\uDD2C Mobile Laboratory")){
                try {
                    execute(myBotService.shareContactEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83C\uDDFA\uD83C\uDDFF Tilni o'zgartirish")){
                try {
                    execute(myBotService.language(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83C\uDDEC\uD83C\uDDE7 Change Language")){
                try {
                    execute(myBotService.language(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83C\uDDF7\uD83C\uDDFA Сменить язык")){
                try {
                    execute(myBotService.language(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (text.equals("\uD83C\uDDFA\uD83C\uDDFF Тилни ўзгартириш")){
                try {
                    execute(myBotService.language(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

        } else if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();

            String data = callbackQuery.getData();
            Long chatId = callbackQuery.getMessage().getChatId();

            Integer messageId = callbackQuery.getMessage().getMessageId();

            if (data.equals("UzbektiliId")) {
                try {
                    execute(myBotService.ozbektilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("lotintiliId")) {
                try {
                    execute(myBotService.kriltilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("englishtiliId")) {
                try {
                    execute(myBotService.ingliztilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("rustiliId")) {
                try {
                    execute(myBotService.rustilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("tavsilotId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.tavsilotmenuUzb(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ПодробностиId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.tavsilotmenuRus(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("DetailsId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.tavsilotmenuEng(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ТафсилотларId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.tavsilotmenuKir(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("hisobotId")){
                try {
                    execute(myBotService.hisbotUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ОтчётId")){
                try {
                    execute(myBotService.hisbotRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ҲисоботId")){
                try {
                    execute(myBotService.hisobotKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ReportId")){
                try {
                    execute(myBotService.hisobotEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("qaytishId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.shohmedkartasimenuUzb(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("қайтишId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.shohmedkartasimenuKir(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("НазадId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.shohmedkartasimenuRus(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("returnId")) {
                EditMessageReplyMarkup editMessageReplyMarkup = new EditMessageReplyMarkup();
                editMessageReplyMarkup.setMessageId(messageId);
                editMessageReplyMarkup.setChatId(chatId);
                editMessageReplyMarkup.setReplyMarkup(myBotService.shohmedkartasimenuEng(chatId));

                try {
                    execute(editMessageReplyMarkup);
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }


            if (data.equals("eskikartaId")) {
                try {
                    execute(myBotService.eskikartanitiklashUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("qoidalarId")) {
                try {
                    execute(myBotService.qoidalarUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("cheklovlarId")) {
                try {
                    execute(myBotService.cheklovlarUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ВосстановитьId")) {
                try {
                    execute(myBotService.cheklovlarRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("ПравилаId")) {
                try {
                    execute(myBotService.cheklovlarRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("ОграниченияId")) {
                try {
                    execute(myBotService.cheklovlarRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("ЭскиId")) {
                try {
                    execute(myBotService.cheklovlarKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("ҚоидаларId")) {
                try {
                    execute(myBotService.cheklovlarKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("ЧекловларId")) {
                try {
                    execute(myBotService.cheklovlarKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("RestoreId")) {
                try {
                    execute(myBotService.cheklovlarEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("RulesId")) {
                try {
                    execute(myBotService.cheklovlarEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("LimitationsId")) {
                try {
                    execute(myBotService.cheklovlarEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("msktId")) {
                try {
                    execute(myBotService.msktUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("mrtId")) {
                try {
                    execute(myBotService.msktUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("uziId")) {
                try {
                    execute(myBotService.msktUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("rentgenId")) {
                try {
                    execute(myBotService.msktUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("mutaxassislarId")) {
                try {
                    execute(myBotService.msktUzb(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("МСКТId")) {
                try {
                    execute(myBotService.msktRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("МРТId")) {
                try {
                    execute(myBotService.msktRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("УЗИId")) {
                try {
                    execute(myBotService.msktRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("РЕНТГЕНId")) {
                try {
                    execute(myBotService.msktRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("СПЕЦИАЛИСТЫId")) {
                try {
                    execute(myBotService.msktRus(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

            if (data.equals("msktkrilId")) {
                try {
                    execute(myBotService.msktKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("mrtKrilId")) {
                try {
                    execute(myBotService.msktKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("uziKrilId")) {
                try {
                    execute(myBotService.msktKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("rentgenKrilId")) {
                try {
                    execute(myBotService.msktKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("mutaxassislarKrilId")) {
                try {
                    execute(myBotService.msktKril(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("MSCTengId")) {
                try {
                    execute(myBotService.msktEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("mrtengId")) {
                try {
                    execute(myBotService.msktEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("UltrasoundId")) {
                try {
                    execute(myBotService.msktEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("X-RayId")) {
                try {
                    execute(myBotService.msktEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("SpecialIdists")) {
                try {
                    execute(myBotService.msktEng(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
            if (data.equals("bekorqilishId")) {
                try {
                    execute(myBotService.ozbektilimenu(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }
        } else if (update.hasMessage() && update.getMessage().hasContact()) {
            Long chatId = update.getMessage().getChatId();

            try {
                execute(myBotService.filial(chatId));
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "shohhospitalbot";
    }

    @Override
    public String getBotToken() {
        return "8240829245:AAG67ez1jkbT7lI1g3yaHEMpkzndoZ5Yz2U";
    }
}