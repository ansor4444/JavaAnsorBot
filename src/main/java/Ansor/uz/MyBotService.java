package Ansor.uz;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class MyBotService {

    public SendMessage language(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Shox Med Bot ga xush kelibsiz!!! \n Tilingizni tanlang:");


        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDF7\uD83C\uDDFA Русский");
        button.setCallbackData("rustiliId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDFA\uD83C\uDDFF O'zbekcha");
        button.setCallbackData("UzbektiliId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDFA\uD83C\uDDFF Ўзбекча");
        button.setCallbackData("lotintiliId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83C\uDDEC\uD83C\uDDE7 English");
        button.setCallbackData("englishtiliId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;


    }
    public SendMessage ozbektilimenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Ushbu bot Shox International Hospital xizmatlari haqida ma'lumot olishingizga yordam beradi.");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCB3 'Shox Med' kartasi");
        row.add(button);
        rowList.add(row);


        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDCDD Fikr-mulohaza \uD83D\uDC4D\uD83D\uDC4E");
        row1.add(button1);
        rowList.add(row1);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83E\uDDFE Qabul");
        row2.add(button2);
        rowList.add(row2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("✅ Natijalar");
        row2.add(button3);


        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("\uD83D\uDE48 Shifokor yozuvini o'qib berish");
        row3.add(button4);
        rowList.add(row3);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("\uD83D\uDD0E Xizmatlarni qidirish (narx)");
        row3.add(button5);


        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("\uD83D\uDCF2 Qo'ng'iroq buyurtma qilish");
        row4.add(button6);
        rowList.add(row4);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("\uD83D\uDE91 Tez yordamni chaqirish");
        row4.add(button7);


        KeyboardRow row5 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("☎\uFE0F Biz bilan bog'lanish");
        row5.add(button8);
        rowList.add(row5);

        KeyboardButton button9 = new KeyboardButton();
        button9.setText("\uD83D\uDCCD Bizning manzillarimiz");
        row5.add(button9);


        KeyboardRow row6 = new KeyboardRow();
        KeyboardButton button10 = new KeyboardButton();
        button10.setText("\uD83D\uDE9A\uD83D\uDD2C Ko'chib yuruvchi laboratoriya");
        row6.add(button10);
        rowList.add(row6);

        KeyboardRow row7 = new KeyboardRow();
        KeyboardButton button11 = new KeyboardButton();
        button11.setText("\uD83C\uDDFA\uD83C\uDDFF Tilni o'zgartirish");
        row7.add(button11);
        rowList.add(row7);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage kriltilimenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Ушбу бот Shox International Hospital хизматлари ҳақида маьлумот олишингизга ёрдам беради.");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCB3 'Shox Med' картаси");
        row.add(button);
        rowList.add(row);


        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDCDD Фикр-мулоҳаза \uD83D\uDC4D\uD83D\uDC4E");
        row1.add(button1);
        rowList.add(row1);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83E\uDDFE Қабул");
        row2.add(button2);
        rowList.add(row2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("✅ Натижалар");
        row2.add(button3);


        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("\uD83D\uDE48 Шифокор ёзувини ўқиб бериш");
        row3.add(button4);
        rowList.add(row3);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("\uD83D\uDD0E Хизматларни қидириш (нарх)");
        row3.add(button5);


        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("\uD83D\uDCF2 Қўнғироқ буюртма қилиш");
        row4.add(button6);
        rowList.add(row4);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("\uD83D\uDE91 Тез ёрдамни чақириш");
        row4.add(button7);


        KeyboardRow row5 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("☎\uFE0F Биз билан боғланиш");
        row5.add(button8);
        rowList.add(row5);

        KeyboardButton button9 = new KeyboardButton();
        button9.setText("\uD83D\uDCCD Бизнинг манзилларимиз");
        row5.add(button9);


        KeyboardRow row6 = new KeyboardRow();
        KeyboardButton button10 = new KeyboardButton();
        button10.setText("\uD83D\uDE9A\uD83D\uDD2C Кўчиб юрувчи лаборатория");
        row6.add(button10);
        rowList.add(row6);

        KeyboardRow row7 = new KeyboardRow();
        KeyboardButton button11 = new KeyboardButton();
        button11.setText("\uD83C\uDDFA\uD83C\uDDFF Тилни ўзгартириш");
        row7.add(button11);
        rowList.add(row7);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;

    }
    public SendMessage rustilimenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Этот бот поможет вам получить информацию об услугах Shox International Hospital.");


        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCB3 Накопительный карта 'Shox Med'");
        row.add(button);
        rowList.add(row);


        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDCDD Отзыв \uD83D\uDC4D\uD83D\uDC4E");
        row1.add(button1);
        rowList.add(row1);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83E\uDDFE Запись");
        row2.add(button2);
        rowList.add(row2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("✅ Результаты");
        row2.add(button3);


        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("\uD83D\uDE48 Разбор почерка направления");
        row3.add(button4);
        rowList.add(row3);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("\uD83D\uDD0E Поиск услуг (цены)");
        row3.add(button5);


        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("\uD83D\uDCF2 Перезвонить мне");
        row4.add(button6);
        rowList.add(row4);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("\uD83D\uDE91 Вызвать скорую");
        row4.add(button7);


        KeyboardRow row5 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("☎\uFE0F Наши контакты");
        row5.add(button8);
        rowList.add(row5);

        KeyboardButton button9 = new KeyboardButton();
        button9.setText("\uD83D\uDCCD Наши локации");
        row5.add(button9);


        KeyboardRow row6 = new KeyboardRow();
        KeyboardButton button10 = new KeyboardButton();
        button10.setText("\uD83D\uDE9A\uD83D\uDD2C Выездная лаборатория");
        row6.add(button10);
        rowList.add(row6);

        KeyboardRow row7 = new KeyboardRow();
        KeyboardButton button11 = new KeyboardButton();
        button11.setText("\uD83C\uDDF7\uD83C\uDDFA Сменить язык");
        row7.add(button11);
        rowList.add(row7);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage ingliztilimenu(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("This bot helps you to get information about services of Shox International Hospital");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCB3 'Shox Med' discount card");
        row.add(button);
        rowList.add(row);


        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("\uD83D\uDCDD Feedback \uD83D\uDC4D\uD83D\uDC4E");
        row1.add(button1);
        rowList.add(row1);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("\uD83E\uDDFE Appointment");
        row2.add(button2);
        rowList.add(row2);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("✅ Results");
        row2.add(button3);


        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("\uD83D\uDE48 Decode doctor's handwritings");
        row3.add(button4);
        rowList.add(row3);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("\uD83D\uDD0E Search for services (price)");
        row3.add(button5);


        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("\uD83D\uDCF2 Request a call");
        row4.add(button6);
        rowList.add(row4);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("\uD83D\uDE91 Call an ambulance");
        row4.add(button7);


        KeyboardRow row5 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("☎\uFE0F Our contacts");
        row5.add(button8);
        rowList.add(row5);

        KeyboardButton button9 = new KeyboardButton();
        button9.setText("\uD83D\uDCCD Our locations");
        row5.add(button9);


        KeyboardRow row6 = new KeyboardRow();
        KeyboardButton button10 = new KeyboardButton();
        button10.setText("\uD83D\uDE9A\uD83D\uDD2C Mobile Laboratory");
        row6.add(button10);
        rowList.add(row6);

        KeyboardRow row7 = new KeyboardRow();
        KeyboardButton button11 = new KeyboardButton();
        button11.setText("\uD83C\uDDEC\uD83C\uDDE7 Change Language");
        row7.add(button11);
        rowList.add(row7);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;

    }

    public SendMessage shohmedkartasiUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Marhamat!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Tafsilotlar");
        button.setCallbackData("tavsilotId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 Elektron karta");
        button.setCallbackData("elektronpochtaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Hisobot");
        button.setCallbackData("hisobotId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅\uFE0F qaytish");
        button.setCallbackData("qaytishuzbId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public InlineKeyboardMarkup shohmedkartasimenuUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Marhamat!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Tafsilotlar");
        button.setCallbackData("tavsilotId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 Elektron karta");
        button.setCallbackData("elektronpochtaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Hisobot");
        button.setCallbackData("hisobotId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅\uFE0F qaytish");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }

    public SendMessage shohmedkartasiRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Пожалуйста!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Подробности");
        button.setCallbackData("ПодробностиId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 Электронная карта");
        button.setCallbackData("ЭлектроннаяId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Отчёт");
        button.setCallbackData("ОтчётId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Назад");
        button.setCallbackData("НазаддId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public InlineKeyboardMarkup shohmedkartasimenuRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Пожалуйста!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Подробности");
        button.setCallbackData("ПодробностиId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 Электронная карта");
        button.setCallbackData("ЭлектроннаяId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Отчёт");
        button.setCallbackData("ОтчётId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Назад");
        button.setCallbackData("НазадId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }

    public SendMessage shohmedkartasiEng(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Welcome!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Details");
        button.setCallbackData("DetailsId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 E-Card");
        button.setCallbackData("E-CardId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Report");
        button.setCallbackData("ReportId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Back");
        button.setCallbackData("BackId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public InlineKeyboardMarkup shohmedkartasimenuEng(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Welcome!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Details");
        button.setCallbackData("DetailsId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 E-Card");
        button.setCallbackData("E-CardId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Report");
        button.setCallbackData("ReportId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Back");
        button.setCallbackData("BackId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }

    public SendMessage shohmedkartasiKir(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Марҳамат!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Тафсилотлар");
        button.setCallbackData("ТафсилотларId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 Электрон карта");
        button.setCallbackData("ЭлектронId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Ҳисобот");
        button.setCallbackData("ҲисоботId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ қайтиш");
        button.setCallbackData("қайтишId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public InlineKeyboardMarkup shohmedkartasimenuKir(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Марҳамат!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCCA Тафсилотлар");
        button.setCallbackData("ТафсилотларId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCB3 Электрон карта");
        button.setCallbackData("ЭлектронId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCC8 Ҳисобот");
        button.setCallbackData("ҲисоботId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ қайтиш");
        button.setCallbackData("қайтишId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }

    public InlineKeyboardMarkup tavsilotmenuRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Пожалуйста!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCE6 Восстановить старую карту");
        button.setCallbackData("ВосстановитьId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCD8 Правила");
        button.setCallbackData("ПравилаId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❗\uFE0F Ограничения");
        button.setCallbackData("ОграниченияId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Назад");
        button.setCallbackData("НазадId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }
    public InlineKeyboardMarkup tavsilotmenuKir(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Марҳамат!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCE6 Эски картани тиклаш");
        button.setCallbackData("ЭскиId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCD8 Қоидалар");
        button.setCallbackData("ҚоидаларId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❗\uFE0F Чекловлар");
        button.setCallbackData("ЧекловларId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Қайтиш");
        button.setCallbackData("ҚайтишId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }
    public InlineKeyboardMarkup tavsilotmenuEng(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Welcome!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCE6 Restore old card");
        button.setCallbackData("RestoreId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCD8 Rules");
        button.setCallbackData("RulesId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❗\uFE0F Limitations");
        button.setCallbackData("LimitationsId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Back");
        button.setCallbackData("BackId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;
    }
    public InlineKeyboardMarkup tavsilotmenuUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Marhamat!");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCE6 Eski kartani tiklash");
        button.setCallbackData("eskikartaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("\uD83D\uDCD8 Qoidalar");
        button.setCallbackData("qoidalarId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❗\uFE0F Cheklovlar");
        button.setCallbackData("cheklovlarId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅\uFE0F Qaytish");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return inlineKeyboardMarkup;

    }

    public SendPhoto electronKartaUzb(Long chatId){
        SendPhoto sendPhoto = new SendPhoto();
        sendPhoto.setChatId(chatId);
        sendPhoto.setPhoto(new InputFile("photo_2025-11-07_19-33-29"));
        sendPhoto.setCaption("\uD83D\uDD11 Karta raqami :  3 007 499 973 776 \n" +
                "Hisoblangan bonuslar :  null \n" +
                "Sarflangan bonuslar :  null \n" +
                "Qoldiq bonus :  null");

        return sendPhoto;
    }

    public SendMessage hisbotUzb(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83E\uDD37 Hech qanday ma'lumot mavjud emas!");
        return sendMessage;
    }
    public SendMessage hisbotRus(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83E\uDD37 Информация отсутствует!");
        return sendMessage;
    }
    public SendMessage hisobotKril(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83E\uDD37 Ҳеч қандай маълумот мавжуд эмас!");
        return sendMessage;
    }
    public SendMessage hisobotEng(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("\uD83E\uDD37 No information available.!");
        return sendMessage;
    }

    public SendMessage eskikartanitiklashUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Yaqinda ishga tushadi...");
        return sendMessage;
    }

    public SendMessage qoidalarUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Yaqinda ishga tushadi...");
        return sendMessage;
    }

    public SendMessage cheklovlarUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Yaqinda ishga tushadi...");
        return sendMessage;
    }
    public SendMessage cheklovlarRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Скоро заработает...");
        return sendMessage;
    }
    public SendMessage cheklovlarKril(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Яқинда ишга тушади....");
        return sendMessage;
    }
    public SendMessage cheklovlarEng(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Coming soon...");
        return sendMessage;
    }

    public SendMessage shareContact(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Iltimos telefon raqamingizni yuboring (Namuna: +998999999999) \uD83D\uDCF2");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCF2 Mening raqamimni yuborish");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("❌ Bekor qilish");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage filial(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Iltimos filialni tanlang:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER");
        button.setCallbackData("shoxmedcenterId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("SHOX INTERNATIONAL HOSPITAL");
        button.setCallbackData("shoxinternationalhospitalId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("MED ZDOROVAYA SEMYA CENTER");
        button.setCallbackData("medzdorovkasemyacenterId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("SHOX MED PEDIATRIYA");
        button.setCallbackData("shoxmedpediatriyaId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED REABILITATSIYA");
        button.setCallbackData("reabilitatsiyaId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON");
        button.setCallbackData("centerAndijonId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        button.setCallbackData("mikrorayonId");
        row.add(button);
        rowList.add(row);


        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER FILIAL");
        button.setCallbackData("centerFilialId");
        row.add(button);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Qaytish");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);



        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);

        return sendMessage;
    }
    public SendMessage shareContactRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Пожалуйста, укажите свой номер телефона (Образец: +998999999999) \uD83D\uDCF2");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCF2 Отправь мой номер");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("❌ Отменить");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage shareContactKril(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Илтимос телефон рақамингизни юборинг (Намуна: +998999999999) \uD83D\uDCF2");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText(" \uD83D\uDCF2 Мeнинг ракамимни юбуруш");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("❌ Бекор қилиш");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage shareContactEng(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Please provide your phone number (e.g. +998999999999) \uD83D\uDCF2");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("\uD83D\uDCF2 Send my phone number");
        button.setRequestContact(true);
        row.add(button);
        rowList.add(row);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("❌ Cancel");
        row1.add(button1);
        rowList.add(row1);

        replyKeyboardMarkup.setKeyboard(rowList);
        replyKeyboardMarkup.setResizeKeyboard(true);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage qabulUzb(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Qabulga yozilish uchun kerakli bo'limni tanlang.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("MSKT");
        button.setCallbackData("msktId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("MRT");
        button.setCallbackData("mrtId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("UZI");
        button.setCallbackData("uziId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("RENTGEN");
        button.setCallbackData("rentgenId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("MUTAXASSISLAR");
        button.setCallbackData("mutaxassislarId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("❌ Bekor qilish");
        button.setCallbackData("bekorqilishId");
        row.add(button);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage qabulRus(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Чтобы записаться на прием, выберите нужный раздел.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("МСКТ");
        button.setCallbackData("МСКТId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("МРТ");
        button.setCallbackData("МРТId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("УЗИ");
        button.setCallbackData("УЗИId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("РЕНТГЕН");
        button.setCallbackData("РЕНТГЕНId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("СПЕЦИАЛИСТЫ");
        button.setCallbackData("СПЕЦИАЛИСТЫId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("❌ Отменить");
        button.setCallbackData("ОтменитьId");
        row.add(button);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage qabulEng(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Select the required section to register for an appointment.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("CT (MSCT)");
        button.setCallbackData("MSCTengId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("MRI");
        button.setCallbackData("mrtengId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Ultrasound (UZI)");
        button.setCallbackData("UltrasoundId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("X-Ray");
        button.setCallbackData("X-RayId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("Specialists");
        button.setCallbackData("SpecialIdists");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("❌ Cancel");
        button.setCallbackData("CancelId");
        row.add(button);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage qabulKril(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Қабулга ёзилиш учун керакли бўлимни танланг.");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("МСКТ");
        button.setCallbackData("msktkrilId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("МРТ");
        button.setCallbackData("mrtKrilId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("УЗИ");
        button.setCallbackData("uziKrilId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("РЕНТГЕН");
        button.setCallbackData("rentgenKrilId");
        row.add(button);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("МУТАХАССИСЛАР");
        button.setCallbackData("mutaxassislarKrilId");
        row.add(button);
        rowList.add(row);

        button = new InlineKeyboardButton();
        button.setText("❌ Бекор қилиш");
        button.setCallbackData("bekorqilishId");
        row.add(button);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage msktUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Iltimos filialni tanlang:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER");
        button.setCallbackData("shoxmedcenterId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX INTERNATIONAL HOSPITSL");
        button.setCallbackData("intenationalId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("MED ZDOROVAYA SEMYA CENTER");
        button.setCallbackData("zdorovayaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED PEDIATRIYA");
        button.setCallbackData("peditriyaId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED REBILITATSIYA");
        button.setCallbackData("rebilitatsiya");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON");
        button.setCallbackData("centerAndijonId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        button.setCallbackData("andijonMikrorayonId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER FILIAL");
        button.setCallbackData("centerfilialId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Qaytish");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❌ Bekor qilish");
        button.setCallbackData("bekorqilishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage msktRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Выберите филиал:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER");
        button.setCallbackData("shoxmedcenterRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX INTERNATIONAL HOSPITSL");
        button.setCallbackData("intenationalRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("MED ZDOROVAYA SEMYA CENTER");
        button.setCallbackData("zdorovayaRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED PEDIATRIYA");
        button.setCallbackData("peditriyaRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED REBILITATSIYA");
        button.setCallbackData("rebilitatsiyaRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON");
        button.setCallbackData("centerAndijonRusId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        button.setCallbackData("andijonMikrorayonRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER FILIAL");
        button.setCallbackData("centerfilialRusId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Назад");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❌ Отменить");
        button.setCallbackData("bekorqilishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage msktKril(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Илтимос филиални танланг:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER");
        button.setCallbackData("shoxmedcenterRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX INTERNATIONAL HOSPITSL");
        button.setCallbackData("intenationalRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("MED ZDOROVAYA SEMYA CENTER");
        button.setCallbackData("zdorovayaRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED PEDIATRIYA");
        button.setCallbackData("peditriyaRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED REBILITATSIYA");
        button.setCallbackData("rebilitatsiyaRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON");
        button.setCallbackData("centerAndijonRusId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        button.setCallbackData("andijonMikrorayonRusId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER FILIAL");
        button.setCallbackData("centerfilialRusId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Қайтиш");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❌ Бекор қилиш");
        button.setCallbackData("bekorqilishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage msktEng(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Please select a branch:");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER");
        button.setCallbackData("shoxmedcenterEngId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX INTERNATIONAL HOSPITSL");
        button.setCallbackData("intenationalEngId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("MED ZDOROVAYA SEMYA CENTER");
        button.setCallbackData("zdorovayaEngId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED PEDIATRIYA");
        button.setCallbackData("peditriyaEngId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED REBILITATSIYA");
        button.setCallbackData("rebilitatsiyaEngId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON");
        button.setCallbackData("centerAndijonEngId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        button.setCallbackData("andijonMikrorayonEngId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("SHOX MED CENTER FILIAL");
        button.setCallbackData("centerfilialEngId");
        row.add(button);
        rowList.add(row);


        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("⬅️ Back");
        button.setCallbackData("qaytishId");
        row.add(button);
        rowList.add(row);

        row = new ArrayList<>();
        button = new InlineKeyboardButton();
        button.setText("❌ Cancel");
        button.setCallbackData("bekorqilishId");
        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage resultsUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Namunada ko'rsatilgandek ID va Parol ni kiriting.  ID bo'sh joy Parol. \n" +
                "\n" +
                "Namuna: 123456 ABCD12");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("❌ Bekor qilish");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage resultsKril(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Намунада кўрсатилгандек ИД ва Парол ни киритинг. ИД бўш жой Парол \n" +
                "\n" +
                "Намуна: 123456 ABCD12");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("❌ Бекор қилиш");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage resultsRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Введите ID и Пароль как указано в примере.  ID пробел Пароль. \n" +
                "\n" +
                "Пример: 123456 ABCD12");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("❌ Отменить");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage resultsEnglish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Enter ID and Password as shown in the example.  ID empty space Password. \n" +
                "\n" +
                "Example: 123456 ABCD12");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("❌ Cancel");
        row.add(button);
        rowList.add(row);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage xizmatlarniQidirishUzb(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Qidirish uchun quyidagi tugmachani bosing \uD83D\uDC47");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Qidirish\u3000📤");
        button.setSwitchInlineQueryCurrentChat("");

        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage xizmatlarniQidirishRus(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Нажмите на кнопку ниже для поиска \uD83D\uDC47");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("поиск\u3000📤");
        button.setSwitchInlineQueryCurrentChat("");

        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage xizmatlarniQidirishKril(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Қидириш учун қуйидаги тугмачани босинг \uD83D\uDC47");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Қидириш\u3000📤");
        button.setSwitchInlineQueryCurrentChat("");

        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage xizmatlarniQidirishEng(Long chatId){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("To search for services press the button below \uD83D\uDC47");

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowList = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();

        InlineKeyboardButton button = new InlineKeyboardButton();
        button.setText("Search\u3000📤");
        button.setSwitchInlineQueryCurrentChat("");

        row.add(button);
        rowList.add(row);

        inlineKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage boglanishUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        sendMessage.setText("✅ SHOX MED CENTER\n" +
                "\uD83D\uDCCD Manzil: Toshkent shahar, Mirobod tumani, Oybek ko'chasi, 34\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (71) 202-02-12\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ SHOX INTERNATIONAL HOSPITAL\n" +
                "\uD83D\uDCCD Manzil: Toshkent shahar, Yakkasaroy tumani, Kichik Xalqa Yo'li ko'chasi, 70a\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-00-17\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ MED ZDOROVAYA SEMYA CENTER\n" +
                "\uD83D\uDCCD Manzil: Toshkent shahar, Chilonzor tumani 11-kvarta, Maqsud Shayx-Zoda ko'chasi, 31A\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-10-51\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ SHOX MED PEDIATRIYA\n" +
                "\uD83D\uDCCD Manzil: Toshkent 4-oʻtish Xushnava, 26/2\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (55) 519-11-83\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ SHOX MED REABILITATSIYA\n" +
                "\uD83D\uDCCD Manzil: Chashtepiskaya 9-tupik ko'chasi, 45.\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (55) 512-11-83\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON\n" +
                "\uD83D\uDCCD Manzil: Andijon shahri, Y. Otabek ko‘chasi 5\n" +
                "Mo‘ljal: Onkologiya va Ruhiy kasalliklar shifoxonasi ortasida \n" +
                "Yo‘nalish: 222 va 33 damas (yo‘nalish oxiri)\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (55) 201-03-00\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON MIKRORAYON\n" +
                "\uD83D\uDCCD Manzil: Andijon shahri, 2-mikrorayon\n" +
                "Mo‘ljal: Evos kafesi yonida\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (55) 202-03-00\n" +
                "\n" +
                "⏱ Ish vaqtlari: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER FILIAL\n" +
                "\uD83D\uDCCD Manzil: Shaxrihon tumani 5 yulduz\n" +
                "Muljal Shaxrihon 5 yulduz shifohonasi\n" +
                "\n" +
                "☎\uFE0F Telefon raqam:\n" +
                " Call center: 1183\n" +
                " +998 (93) 811-68-18\n" +
                "\n" +
                "⏱ Ish vaqtlari: 07:00 - 16:00.");


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage boglanishKril(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        sendMessage.setText("✅ SHOX MED CENTER\n" +
                "\uD83D\uDCCD Манзил: Тошкент шаҳар, Миробод тумани, Ойбек кўчаси, 34\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (71) 202-02-12\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ SHOX INTERNATIONAL HOSPITAL\n" +
                "\uD83D\uDCCD Манзил: Тошкент шаҳар, Яккасарой тумани, Кичик Халқа Йўли кўчаси, 70а\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-00-17\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ MED ZDOROVAYA SEMYA CENTER\n" +
                "\uD83D\uDCCD Манзил: Тошкент шаҳар, Чилонзор тумани 11-кварта, Мақсуд Шайх-Зода кўчаси, 31A\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-10-51\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ SHOX MED PEDIATRIYA\n" +
                "\uD83D\uDCCD Манзил: Тошкент 4-ўтиш Хушнава, 26/2\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (55) 519-11-83\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ SHOX MED REABILITATSIYA\n" +
                "\uD83D\uDCCD Манзил: Чаштепиская 9-тупик кўчаси, 45.\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (55) 512-11-83\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON\n" +
                "\uD83D\uDCCD Манзил: Андижон шаҳри, Й. Отабек кўчаси 5\n" +
                "Мўлжал: Онкология ва Руҳий касалликлар шифохонаси ортасида \n" +
                "Йўналиш: 222 ва 33 дамас (йўналиш охири)\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (55) 201-03-00\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON MIKRORAYON\n" +
                "\uD83D\uDCCD Манзил: Андижон шаҳри, 2-микрорайон\n" +
                "Мўлжал: Эвос кафеси ёнида\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (55) 202-03-00\n" +
                "\n" +
                "⏱ Иш вақтлари: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER FILIAL\n" +
                "\uD83D\uDCCD Манзил: Шахриҳон тумани 5 юлдуз\n" +
                "Мулжал Шахриҳон 5 юлдуз шифоҳонаси\n" +
                "\n" +
                "☎\uFE0F Телефон рақам:\n" +
                " Call center: 1183\n" +
                " +998 (93) 811-68-18\n" +
                "\n" +
                "⏱ Иш вақтлари: 07:00 - 16:00.");
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage boglanishRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        sendMessage.setText("✅ SHOX MED CENTER\n" +
                "\uD83D\uDCCD Адрес: Город Ташкент, Мирабадский район, ул. Ойбека, д. 34\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (71) 202-02-12\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ SHOX INTERNATIONAL HOSPITAL\n" +
                "\uD83D\uDCCD Адрес: Город Ташкент, Яккасарайский район, ул. Кичик Халка Йули, д. 70а\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-00-17\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ MED ZDOROVAYA SEMYA CENTER\n" +
                "\uD83D\uDCCD Адрес: Город Ташкент, Чиланзар 11 квартал, улица Максуда Шейх-Заде, дом 31А\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-10-51\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ SHOX MED PEDIATRIYA\n" +
                "\uD83D\uDCCD Адрес: г. Ташкент 4-й проезд Хушнаво, 26/2\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (55) 519-11-83\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ SHOX MED REABILITATSIYA\n" +
                "\uD83D\uDCCD Адрес: Чаштепиская 9-й тупик, 45.\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (55) 512-11-83\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON\n" +
                "\uD83D\uDCCD Адрес: г. Андижан, ул. Ы. Отабека, 5\n" +
                "Ориентир: Между онкологической и психиатрической больницами\n" +
                "Маршрут: 222 и 33 дама (конец маршрута)\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (55) 201-03-00\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON MIKRORAYON\n" +
                "\uD83D\uDCCD Адрес: г. Андижан, 2-й микрорайон\n" +
                "Ориентир: рядом с кафе «Эвос»\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (55) 202-03-00\n" +
                "\n" +
                "⏱ Рабочее время: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER FILIAL\n" +
                "\uD83D\uDCCD Адрес: Шахриханский район 5 звезд\n" +
                "Мулджал Шахрихан 5 звездная больница\n" +
                "\n" +
                "☎\uFE0F Телефонный номер:\n" +
                " Call center: 1183\n" +
                " +998 (93) 811-68-18\n" +
                "\n" +
                "⏱ Рабочее время: 07:00 - 16:00.");
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage boglanishEnglish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        sendMessage.setText("✅ SHOX MED CENTER\n" +
                "\uD83D\uDCCD Address: Tashkent city, Mirabad district, Oybek street, 34\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (71) 202-02-12\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ SHOX INTERNATIONAL HOSPITAL\n" +
                "\uD83D\uDCCD Address: Tashkent city, Yakkasaray district, Kichik Halqa Yuli street, 70a\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-00-17\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ MED ZDOROVAYA SEMYA CENTER\n" +
                "\uD83D\uDCCD Address: Tashkent city, Chilanzar 11-district, Maqsud Sheyh-Zada street, 31A\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (71) 207-10-51\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ SHOX MED PEDIATRIYA\n" +
                "\uD83D\uDCCD Address: Tashkent 4th passage Khushnava, 26/2\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (55) 519-11-83\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ SHOX MED REABILITATSIYA\n" +
                "\uD83D\uDCCD Address: Chashtepiskaya 9th dead end, 45.\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (55) 512-11-83\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON\n" +
                "\uD83D\uDCCD Address: Andijan city, Y. Otabek street 5\n" +
                "Landmark: Between Oncology and Psychiatric Hospital \n" +
                "Route: 222 and 33 damas (end of route)\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (55) 201-03-00\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER ANDIJON MIKRORAYON\n" +
                "\uD83D\uDCCD Address: Andijan city, 2nd microdistrict\n" +
                "Landmark: Next to Evos cafe\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (55) 202-03-00\n" +
                "\n" +
                "⏱ Working hours: 24/7.\n" +
                "\n" +
                "✅ SHOX MED CENTER FILIAL\n" +
                "\uD83D\uDCCD Address: Shahrikhan district 5 stars\n" +
                "Muljal Shahrikhan 5 star hospital\n" +
                "\n" +
                "☎\uFE0F Phone number:\n" +
                " Call center: 1183\n" +
                " +998 (93) 811-68-18\n" +
                "\n" +
                "⏱ Working hours: 07:00 - 16:00.");
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    public SendMessage mahalllaUzb(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Iltimos filialni tanlang:");
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("SHOX MED CENTER");
        row.add(button);
        rowList.add(row);
        KeyboardButton button1 = new KeyboardButton();
        button1.setText("SHOX INTERNATIONAL HOSPITAL");
        row.add(button1);
        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("MED ZDOROVAYA SEMYA CENTER");
        row1.add(button2);
        rowList.add(row1);
        KeyboardButton button3 = new KeyboardButton();
        button3.setText("SHOX MED PEDIATRIYA");
        row1.add(button3);
        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("SHOX MED REABILITATSIYA");
        row2.add(button4);
        rowList.add(row2);
        KeyboardButton button5 = new KeyboardButton();
        button5.setText("SHOX MED CENTER ANDIJON");
        row2.add(button5);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        row3.add(button6);
        rowList.add(row3);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("SHOX MED CENTER FILIAL");
        row3.add(button7);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("⬅\uFE0F Qaytish");
        row4.add(button8);
        rowList.add(row4);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage mahalllaKril(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Илтимос филиални танланг:");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("SHOX MED CENTER");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("SHOX INTERNATIONAL HOSPITAL");
        row.add(button1);


        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("MED ZDOROVAYA SEMYA CENTER");
        row1.add(button2);
        rowList.add(row1);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("SHOX MED PEDIATRIYA");
        row1.add(button3);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("SHOX MED REABILITATSIYA");
        row2.add(button4);
        rowList.add(row2);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("SHOX MED CENTER ANDIJON");
        row2.add(button5);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        row3.add(button6);
        rowList.add(row3);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("SHOX MED CENTER FILIAL");
        row3.add(button7);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("⬅\uFE0F Қайтиш");
        row4.add(button8);
        rowList.add(row4);


        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;

    }
    public SendMessage mahalllaRus(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Выберите филиал:");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("SHOX MED CENTER");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("SHOX INTERNATIONAL HOSPITAL");
        row.add(button1);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("MED ZDOROVAYA SEMYA CENTER");
        row1.add(button2);
        rowList.add(row1);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("SHOX MED PEDIATRIYA");
        row1.add(button3);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("SHOX MED REABILITATSIYA");
        row2.add(button4);
        rowList.add(row2);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("SHOX MED CENTER ANDIJON");
        row2.add(button5);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        row3.add(button6);
        rowList.add(row3);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("SHOX MED CENTER FILIAL");
        row3.add(button7);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("⬅\uFE0F Вернуться");
        row4.add(button8);
        rowList.add(row4);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
    public SendMessage mahalllaEnglish(Long chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Please select a branch:");

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowList = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton button = new KeyboardButton();
        button.setText("SHOX MED CENTER");
        row.add(button);
        rowList.add(row);

        KeyboardButton button1 = new KeyboardButton();
        button1.setText("SHOX INTERNATIONAL HOSPITAL");
        row.add(button1);

        KeyboardRow row1 = new KeyboardRow();
        KeyboardButton button2 = new KeyboardButton();
        button2.setText("MED ZDOROVAYA SEMYA CENTER");
        row1.add(button2);
        rowList.add(row1);

        KeyboardButton button3 = new KeyboardButton();
        button3.setText("SHOX MED PEDIATRIYA");
        row1.add(button3);

        KeyboardRow row2 = new KeyboardRow();
        KeyboardButton button4 = new KeyboardButton();
        button4.setText("SHOX MED REABILITATSIYA");
        row2.add(button4);
        rowList.add(row2);

        KeyboardButton button5 = new KeyboardButton();
        button5.setText("SHOX MED CENTER ANDIJON");
        row2.add(button5);

        KeyboardRow row3 = new KeyboardRow();
        KeyboardButton button6 = new KeyboardButton();
        button6.setText("SHOX MED CENTER ANDIJON MIKRORAYON");
        row3.add(button6);
        rowList.add(row3);

        KeyboardButton button7 = new KeyboardButton();
        button7.setText("SHOX MED CENTER FILIAL");
        row3.add(button7);

        KeyboardRow row4 = new KeyboardRow();
        KeyboardButton button8 = new KeyboardButton();
        button8.setText("⬅\uFE0F Back");
        row4.add(button8);
        rowList.add(row4);

        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(rowList);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }
}