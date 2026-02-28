package com.astrapay.service;

import com.astrapay.common.response.BaseResponse;
import com.astrapay.dto.request.ReqNoteDto;
import com.astrapay.dto.response.ResCreateNoteDto;
import com.astrapay.dto.response.ResDeleteNoteDto;
import com.astrapay.dto.response.ResGetNoteDto;
import java.util.List;

public interface NoteService {
    BaseResponse<List<ResGetNoteDto>> getAllNotes();
    BaseResponse<ResGetNoteDto> getNoteById(int id);
    BaseResponse<ResCreateNoteDto> createNote(ReqNoteDto request);
    BaseResponse<ResDeleteNoteDto> deleteNote(int id);
}
