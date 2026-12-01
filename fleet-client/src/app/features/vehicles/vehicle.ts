import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { VehicleDto } from '../../core/fleet.models';

@Injectable({
  providedIn: 'root',
})
export class VehicleService {
  private http = inject(HttpClient);
  private readonly baseUrl = 'http://localhost:8080/api/vehicles';

  getVehicles(): Observable<VehicleDto[]> {
    return this.http.get<VehicleDto[]>(this.baseUrl);
  }
}
