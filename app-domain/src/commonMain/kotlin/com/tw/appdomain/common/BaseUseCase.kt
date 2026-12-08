package com.tw.appdomain.common

import kotlinx.coroutines.flow.Flow

abstract class BaseUseCase {
	abstract class WithParams<PARAMS, RESULT>: BaseUseCase() {
		protected abstract fun onExecute(params: PARAMS): Flow<RESULT>

		fun build(params: PARAMS): Flow<RESULT> {
			return onExecute(params)
		}
	}

	abstract class WithOutParams<RESULT>: BaseUseCase() {
		protected abstract fun onExecute(): Flow<RESULT>

		fun build(): Flow<RESULT> {
			return onExecute()
		}
  }
}