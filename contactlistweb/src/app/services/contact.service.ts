import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ContactDTO } from '../model/ContactDTO';
import { ContactFilter } from '../model/contact-filter';
import { PageResponse } from '../model/page-response';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ContactService {

  private http = inject(HttpClient);
  private readonly BASE_URL = `${environment.apiUrl}/contacts`;

  list(page = 0, size = 10, sort = 'name,asc', criteria: ContactFilter = {}): Observable<PageResponse<ContactDTO>> {

    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString())
      .set('sort', sort);

    const name = criteria.name?.trim();
    if (name) {
      params = params.set('name', name);
    }

    const email = criteria.email?.trim();
    if (email) {
      params = params.set('email', email);
    }

    const uf = criteria.uf?.trim().toUpperCase();
    if (uf) {
      params = params.set('uf', uf);
    }

    const localidade = criteria.localidade?.trim();
    if (localidade) {
      params = params.set('localidade', localidade);
    }

    return this.http.get<PageResponse<ContactDTO>>(this.BASE_URL, { params });
  }

  findById(id: number): Observable<ContactDTO> {
    return this.http.get<ContactDTO>(`${this.BASE_URL}/${id}`);
  }

  create(contact: ContactDTO): Observable<ContactDTO> {
    return this.http.post<ContactDTO>(this.BASE_URL, contact);
  }

  update(id: number, contact: ContactDTO): Observable<ContactDTO> {
    return this.http.put<ContactDTO>(`${this.BASE_URL}/${id}`, contact);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.BASE_URL}/${id}`);
  }

}
